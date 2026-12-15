// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class tj5 extends zf9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public pj5 f;
    public String h;
    public int n;
    public final /* synthetic */ uj5 r;

    public tj5(uj5 uj5Var, Context context) {
        this.r = uj5Var;
        this.c = context;
        C(true);
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        return d(bh9Var.b()) == 0;
    }

    public final void E(String str) {
        uj5 uj5Var = this.r;
        if (uj5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ag9 ag9Var = uj5Var.d;
            if (isEmpty) {
                ag9Var.setBackground(null);
            } else {
                xyb.h(vxb.X5, uj5Var.getResourceProvider(), ag9Var);
            }
        }
        if (this.n != 0) {
            uj5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        pj5 pj5Var = this.f;
        if (pj5Var != null) {
            bm.r(pj5Var);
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
        tcb tcbVar = uj5Var.b;
        if (isEmpty2) {
            tcbVar.setVisibility(8);
            uj5Var.b.e(false, true);
            return;
        }
        int visibility = tcbVar.getVisibility();
        tcb tcbVar2 = uj5Var.b;
        if (visibility != 0) {
            tcbVar2.setVisibility(0);
            uj5Var.b.e(true, false);
        } else {
            tcbVar2.e(true, true);
        }
        pj5 pj5Var2 = new pj5(this, str, (byte) 2);
        this.f = pj5Var2;
        bm.g3(pj5Var2, 300L);
    }

    @Override // fg9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // fg9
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

    @Override // fg9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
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
        kdb kdbVar = (kdb) bh9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        kdbVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        uj5 uj5Var = this.r;
        rxb resourceProvider = uj5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new cs4(vxb.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            kdbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new cs4(vxb.k6, resourceProvider), length, lowerCase.length() + length, 0);
            kdbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = uj5Var.r;
        kdbVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : uj5Var.e0(uj5Var.w) != null ? uj5Var.e0(uj5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        kdb kdbVar;
        if (i != 0) {
            int i2 = vxb.v6;
            uj5 uj5Var = this.r;
            tl5 tl5Var = new tl5(this.c, i2, 21, 0, 0, false, false, uj5Var.getResourceProvider());
            tl5Var.setText(fi6.M0(uj5Var.O ? 2131752078 : 2131752077, null));
            kdbVar = tl5Var;
        } else {
            kdb kdbVar2 = new kdb(this.c, 3);
            xyb.h(vxb.X5, null, kdbVar2);
            kdbVar = kdbVar2;
        }
        kdbVar.setLayoutParams(new ng9(-1, -2));
        return new kf9(kdbVar);
    }
}
