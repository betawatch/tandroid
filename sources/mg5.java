// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mg5 extends sb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public oh4 f;
    public String h;
    public int n;
    public final /* synthetic */ ng5 r;

    public mg5(ng5 ng5Var, Context context) {
        this.r = ng5Var;
        this.c = context;
        C(true);
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return d(yc9Var.b()) == 0;
    }

    public final void E(String str) {
        ng5 ng5Var = this.r;
        if (ng5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            tb9 tb9Var = ng5Var.d;
            if (isEmpty) {
                tb9Var.setBackground(null);
            } else {
                aub.h(ctb.d6, ng5Var.getResourceProvider(), tb9Var);
            }
        }
        if (this.n != 0) {
            ng5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        oh4 oh4Var = this.f;
        if (oh4Var != null) {
            gl.r(oh4Var);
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
        z7b z7bVar = ng5Var.b;
        if (isEmpty2) {
            z7bVar.setVisibility(8);
            ng5Var.b.e(false, true);
            return;
        }
        int visibility = z7bVar.getVisibility();
        z7b z7bVar2 = ng5Var.b;
        if (visibility != 0) {
            z7bVar2.setVisibility(0);
            ng5Var.b.e(true, false);
        } else {
            z7bVar2.e(true, true);
        }
        oh4 oh4Var2 = new oh4(this, str, (byte) 28);
        this.f = oh4Var2;
        gl.e3(oh4Var2, 300L);
    }

    @Override // bc9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // bc9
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

    @Override // bc9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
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
        q8b q8bVar = (q8b) yc9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        q8bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        ng5 ng5Var = this.r;
        ysb resourceProvider = ng5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new hq4(ctb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            q8bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new hq4(ctb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            q8bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ng5Var.r;
        q8bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : ng5Var.c0(ng5Var.w) != null ? ng5Var.c0(ng5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        q8b q8bVar;
        if (i != 0) {
            int i2 = ctb.B6;
            ng5 ng5Var = this.r;
            mi5 mi5Var = new mi5(this.c, i2, 21, 0, 0, false, false, ng5Var.getResourceProvider());
            mi5Var.setText(ve6.M0(ng5Var.O ? 2131752076 : 2131752075, null));
            q8bVar = mi5Var;
        } else {
            q8b q8bVar2 = new q8b(this.c, 3);
            aub.h(ctb.d6, null, q8bVar2);
            q8bVar = q8bVar2;
        }
        q8bVar.setLayoutParams(new kc9(-1, -2));
        return new db9(q8bVar);
    }
}
