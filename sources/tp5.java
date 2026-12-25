// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class tp5 extends tn9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public af5 f;
    public String h;
    public int n;
    public final /* synthetic */ up5 r;

    public tp5(up5 up5Var, Context context) {
        this.r = up5Var;
        this.c = context;
        C(true);
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        return d(vo9Var.b()) == 0;
    }

    public final void E(String str) {
        up5 up5Var = this.r;
        if (up5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            un9 un9Var = up5Var.d;
            if (isEmpty) {
                un9Var.setBackground(null);
            } else {
                f8c.h(d7c.X5, up5Var.getResourceProvider(), un9Var);
            }
        }
        if (this.n != 0) {
            up5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        af5 af5Var = this.f;
        if (af5Var != null) {
            cn.r(af5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        plb plbVar = up5Var.b;
        if (isEmpty2) {
            plbVar.setVisibility(8);
            up5Var.b.e(false, true);
            return;
        }
        int visibility = plbVar.getVisibility();
        plb plbVar2 = up5Var.b;
        if (visibility != 0) {
            plbVar2.setVisibility(0);
            up5Var.b.e(true, false);
        } else {
            plbVar2.e(true, true);
        }
        af5 af5Var2 = new af5(this, str, (byte) 11);
        this.f = af5Var2;
        cn.h3(af5Var2, 300L);
    }

    @Override // zn9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // zn9
    public final long c(int i) {
        if (d(i) != 0) {
            return -1L;
        }
        ArrayList arrayList = i > this.d.size() ? this.e : this.d;
        if (i > this.d.size()) {
            i = (i - this.d.size()) - 1;
        }
        return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
    }

    @Override // zn9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        ArrayList arrayList;
        if (d(i) != 0) {
            return;
        }
        boolean z = i > this.d.size();
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        hmb hmbVar = (hmb) vo9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        hmbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        up5 up5Var = this.r;
        z6c resourceProvider = up5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new dx4(d7c.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            hmbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new dx4(d7c.k6, resourceProvider), length, lowerCase.length() + length, 0);
            hmbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = up5Var.r;
        hmbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : up5Var.k0(up5Var.w) != null ? up5Var.k0(up5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        hmb hmbVar;
        if (i != 0) {
            int i2 = d7c.v6;
            up5 up5Var = this.r;
            tr5 tr5Var = new tr5(this.c, i2, 21, 0, 0, false, false, up5Var.getResourceProvider());
            tr5Var.setText(uo6.M0(up5Var.R ? 2131752042 : 2131752041, null));
            hmbVar = tr5Var;
        } else {
            hmb hmbVar2 = new hmb(this.c, 3);
            f8c.h(d7c.X5, null, hmbVar2);
            hmbVar = hmbVar2;
        }
        hmbVar.setLayoutParams(new ho9(-1, -2));
        return new en9(hmbVar);
    }
}
