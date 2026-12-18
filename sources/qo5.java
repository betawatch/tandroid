// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qo5 extends an9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public dg5 f;
    public String h;
    public int n;
    public final /* synthetic */ ro5 r;

    public qo5(ro5 ro5Var, Context context) {
        this.r = ro5Var;
        this.c = context;
        C(true);
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        return d(co9Var.b()) == 0;
    }

    public final void E(String str) {
        ro5 ro5Var = this.r;
        if (ro5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            bn9 bn9Var = ro5Var.d;
            if (isEmpty) {
                bn9Var.setBackground(null);
            } else {
                m7c.h(j6c.X5, ro5Var.getResourceProvider(), bn9Var);
            }
        }
        if (this.n != 0) {
            ro5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        dg5 dg5Var = this.f;
        if (dg5Var != null) {
            cm.r(dg5Var);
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
        rkb rkbVar = ro5Var.b;
        if (isEmpty2) {
            rkbVar.setVisibility(8);
            ro5Var.b.e(false, true);
            return;
        }
        int visibility = rkbVar.getVisibility();
        rkb rkbVar2 = ro5Var.b;
        if (visibility != 0) {
            rkbVar2.setVisibility(0);
            ro5Var.b.e(true, false);
        } else {
            rkbVar2.e(true, true);
        }
        dg5 dg5Var2 = new dg5(this, str, (byte) 9);
        this.f = dg5Var2;
        cm.g3(dg5Var2, 300L);
    }

    @Override // gn9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // gn9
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

    @Override // gn9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // gn9
    public final void t(co9 co9Var, int i) {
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
        ilb ilbVar = (ilb) co9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        ilbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ro5 ro5Var = this.r;
        f6c resourceProvider = ro5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new bw4(j6c.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            ilbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new bw4(j6c.k6, resourceProvider), length, lowerCase.length() + length, 0);
            ilbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ro5Var.r;
        ilbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ro5Var.k0(ro5Var.w) != null ? ro5Var.k0(ro5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        ilb ilbVar;
        if (i != 0) {
            int i2 = j6c.v6;
            ro5 ro5Var = this.r;
            qq5 qq5Var = new qq5(this.c, i2, 21, 0, 0, false, false, ro5Var.getResourceProvider());
            qq5Var.setText(on6.M0(ro5Var.R ? 2131752078 : 2131752077, null));
            ilbVar = qq5Var;
        } else {
            ilb ilbVar2 = new ilb(this.c, 3);
            m7c.h(j6c.X5, null, ilbVar2);
            ilbVar = ilbVar2;
        }
        ilbVar.setLayoutParams(new on9(-1, -2));
        return new lm9(ilbVar);
    }
}
