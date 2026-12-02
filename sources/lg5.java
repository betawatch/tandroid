// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class lg5 extends tb9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public nh4 f;
    public String h;
    public int n;
    public final /* synthetic */ mg5 r;

    public lg5(mg5 mg5Var, Context context) {
        this.r = mg5Var;
        this.c = context;
        C(true);
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return d(zc9Var.b()) == 0;
    }

    public final void E(String str) {
        mg5 mg5Var = this.r;
        if (mg5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ub9 ub9Var = mg5Var.d;
            if (isEmpty) {
                ub9Var.setBackground(null);
            } else {
                cub.h(etb.d6, mg5Var.getResourceProvider(), ub9Var);
            }
        }
        if (this.n != 0) {
            mg5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        nh4 nh4Var = this.f;
        if (nh4Var != null) {
            gl.r(nh4Var);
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
        a8b a8bVar = mg5Var.b;
        if (isEmpty2) {
            a8bVar.setVisibility(8);
            mg5Var.b.e(false, true);
            return;
        }
        int visibility = a8bVar.getVisibility();
        a8b a8bVar2 = mg5Var.b;
        if (visibility != 0) {
            a8bVar2.setVisibility(0);
            mg5Var.b.e(true, false);
        } else {
            a8bVar2.e(true, true);
        }
        nh4 nh4Var2 = new nh4(this, str, (byte) 28);
        this.f = nh4Var2;
        gl.e3(nh4Var2, 300L);
    }

    @Override // cc9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // cc9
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

    @Override // cc9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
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
        r8b r8bVar = (r8b) zc9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        r8bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        mg5 mg5Var = this.r;
        atb resourceProvider = mg5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new gq4(etb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            r8bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new gq4(etb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            r8bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mg5Var.r;
        r8bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : mg5Var.d0(mg5Var.w) != null ? mg5Var.d0(mg5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        r8b r8bVar;
        if (i != 0) {
            int i2 = etb.B6;
            mg5 mg5Var = this.r;
            li5 li5Var = new li5(this.c, i2, 21, 0, 0, false, false, mg5Var.getResourceProvider());
            li5Var.setText(ue6.M0(mg5Var.O ? 2131752076 : 2131752075, null));
            r8bVar = li5Var;
        } else {
            r8b r8bVar2 = new r8b(this.c, 3);
            cub.h(etb.d6, null, r8bVar2);
            r8bVar = r8bVar2;
        }
        r8bVar.setLayoutParams(new lc9(-1, -2));
        return new eb9(r8bVar);
    }
}
