// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class of5 extends qa9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vf4 f;
    public String h;
    public int n;
    public final /* synthetic */ pf5 r;

    public of5(pf5 pf5Var, Context context) {
        this.r = pf5Var;
        this.c = context;
        C(true);
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        return d(ub9Var.b()) == 0;
    }

    public final void E(String str) {
        pf5 pf5Var = this.r;
        if (pf5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ra9 ra9Var = pf5Var.d;
            if (isEmpty) {
                ra9Var.setBackground(null);
            } else {
                vsb.h(xrb.d6, pf5Var.getResourceProvider(), ra9Var);
            }
        }
        if (this.n != 0) {
            pf5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        vf4 vf4Var = this.f;
        if (vf4Var != null) {
            hl.r(vf4Var);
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
        u6b u6bVar = pf5Var.b;
        if (isEmpty2) {
            u6bVar.setVisibility(8);
            pf5Var.b.e(false, true);
            return;
        }
        int visibility = u6bVar.getVisibility();
        u6b u6bVar2 = pf5Var.b;
        if (visibility != 0) {
            u6bVar2.setVisibility(0);
            pf5Var.b.e(true, false);
        } else {
            u6bVar2.e(true, true);
        }
        vf4 vf4Var2 = new vf4(this, str, (byte) 29);
        this.f = vf4Var2;
        hl.e3(vf4Var2, 300L);
    }

    @Override // xa9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // xa9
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

    @Override // xa9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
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
        l7b l7bVar = (l7b) ub9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        l7bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        pf5 pf5Var = this.r;
        trb resourceProvider = pf5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new kp4(xrb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            l7bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new kp4(xrb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            l7bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = pf5Var.r;
        l7bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : pf5Var.c0(pf5Var.w) != null ? pf5Var.c0(pf5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        l7b l7bVar;
        if (i != 0) {
            int i2 = xrb.B6;
            pf5 pf5Var = this.r;
            oh5 oh5Var = new oh5(this.c, i2, 21, 0, 0, false, false, pf5Var.getResourceProvider());
            oh5Var.setText(xd6.M0(pf5Var.O ? 2131752076 : 2131752075, null));
            l7bVar = oh5Var;
        } else {
            l7b l7bVar2 = new l7b(this.c, 3);
            vsb.h(xrb.d6, null, l7bVar2);
            l7bVar = l7bVar2;
        }
        l7bVar.setLayoutParams(new gb9(-1, -2));
        return new ba9(l7bVar);
    }
}
