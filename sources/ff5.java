// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ff5 extends t99 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public vf4 f;
    public String h;
    public int n;
    public final /* synthetic */ gf5 r;

    public ff5(gf5 gf5Var, Context context) {
        this.r = gf5Var;
        this.c = context;
        C(true);
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        return d(xa9Var.b()) == 0;
    }

    public final void E(String str) {
        gf5 gf5Var = this.r;
        if (gf5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            u99 u99Var = gf5Var.d;
            if (isEmpty) {
                u99Var.setBackground(null);
            } else {
                asb.h(brb.d6, gf5Var.getResourceProvider(), u99Var);
            }
        }
        if (this.n != 0) {
            gf5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        vf4 vf4Var = this.f;
        if (vf4Var != null) {
            hm.r(vf4Var);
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
        v5b v5bVar = gf5Var.b;
        if (isEmpty2) {
            v5bVar.setVisibility(8);
            gf5Var.b.e(false, true);
            return;
        }
        int visibility = v5bVar.getVisibility();
        v5b v5bVar2 = gf5Var.b;
        if (visibility != 0) {
            v5bVar2.setVisibility(0);
            gf5Var.b.e(true, false);
        } else {
            v5bVar2.e(true, true);
        }
        vf4 vf4Var2 = new vf4(this, str, (byte) 29);
        this.f = vf4Var2;
        hm.d3(vf4Var2, 300L);
    }

    @Override // aa9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // aa9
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

    @Override // aa9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // aa9
    public final void t(xa9 xa9Var, int i) {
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
        m6b m6bVar = (m6b) xa9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        m6bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        gf5 gf5Var = this.r;
        wqb resourceProvider = gf5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new kp4(brb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            m6bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new kp4(brb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            m6bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = gf5Var.r;
        m6bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : gf5Var.d0(gf5Var.w) != null ? gf5Var.d0(gf5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        m6b m6bVar;
        if (i != 0) {
            int i2 = brb.B6;
            gf5 gf5Var = this.r;
            fh5 fh5Var = new fh5(this.c, i2, 21, 0, 0, false, false, gf5Var.getResourceProvider());
            fh5Var.setText(nd6.M0(gf5Var.O ? 2131752052 : 2131752051, null));
            m6bVar = fh5Var;
        } else {
            m6b m6bVar2 = new m6b(this.c, 3);
            asb.h(brb.d6, null, m6bVar2);
            m6bVar = m6bVar2;
        }
        m6bVar.setLayoutParams(new ja9(-1, -2));
        return new e99(m6bVar);
    }
}
