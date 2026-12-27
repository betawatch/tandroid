// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class op5 extends no9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public xe5 f;
    public String h;
    public int n;
    public final /* synthetic */ pp5 r;

    public op5(pp5 pp5Var, Context context) {
        this.r = pp5Var;
        this.c = context;
        C(true);
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        return d(pp9Var.b()) == 0;
    }

    public final void E(String str) {
        pp5 pp5Var = this.r;
        if (pp5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            oo9 oo9Var = pp5Var.d;
            if (isEmpty) {
                oo9Var.setBackground(null);
            } else {
                qsd.h(ord.X5, pp5Var.getResourceProvider(), oo9Var);
            }
        }
        if (this.n != 0) {
            pp5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        xe5 xe5Var = this.f;
        if (xe5Var != null) {
            an.r(xe5Var);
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
        hmb hmbVar = pp5Var.b;
        if (isEmpty2) {
            hmbVar.setVisibility(8);
            pp5Var.b.e(false, true);
            return;
        }
        int visibility = hmbVar.getVisibility();
        hmb hmbVar2 = pp5Var.b;
        if (visibility != 0) {
            hmbVar2.setVisibility(0);
            pp5Var.b.e(true, false);
        } else {
            hmbVar2.e(true, true);
        }
        xe5 xe5Var2 = new xe5(this, str, (byte) 11);
        this.f = xe5Var2;
        an.i3(xe5Var2, 300L);
    }

    @Override // to9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // to9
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

    @Override // to9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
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
        zmb zmbVar = (zmb) pp9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        zmbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        pp5 pp5Var = this.r;
        krd resourceProvider = pp5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new zw4(ord.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            zmbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new zw4(ord.k6, resourceProvider), length, lowerCase.length() + length, 0);
            zmbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pp5Var.r;
        zmbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : pp5Var.l0(pp5Var.w) != null ? pp5Var.l0(pp5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        zmb zmbVar;
        if (i != 0) {
            int i2 = ord.v6;
            pp5 pp5Var = this.r;
            or5 or5Var = new or5(this.c, i2, 21, 0, 0, false, false, pp5Var.getResourceProvider());
            or5Var.setText(qo6.M0(pp5Var.R ? 2131752042 : 2131752041, null));
            zmbVar = or5Var;
        } else {
            zmb zmbVar2 = new zmb(this.c, 3);
            qsd.h(ord.X5, null, zmbVar2);
            zmbVar = zmbVar2;
        }
        zmbVar.setLayoutParams(new bp9(-1, -2));
        return new yn9(zmbVar);
    }
}
