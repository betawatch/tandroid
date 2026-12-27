// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mp5 extends on9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public xe5 f;
    public String h;
    public int n;
    public final /* synthetic */ np5 r;

    public mp5(np5 np5Var, Context context) {
        this.r = np5Var;
        this.c = context;
        C(true);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return d(qo9Var.b()) == 0;
    }

    public final void E(String str) {
        np5 np5Var = this.r;
        if (np5Var.R) {
            boolean isEmpty = TextUtils.isEmpty(str);
            pn9 pn9Var = np5Var.d;
            if (isEmpty) {
                pn9Var.setBackground(null);
            } else {
                hrd.h(fqd.X5, np5Var.getResourceProvider(), pn9Var);
            }
        }
        if (this.n != 0) {
            np5Var.getConnectionsManager().cancelRequest(this.n, true);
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
        ilb ilbVar = np5Var.b;
        if (isEmpty2) {
            ilbVar.setVisibility(8);
            np5Var.b.e(false, true);
            return;
        }
        int visibility = ilbVar.getVisibility();
        ilb ilbVar2 = np5Var.b;
        if (visibility != 0) {
            ilbVar2.setVisibility(0);
            np5Var.b.e(true, false);
        } else {
            ilbVar2.e(true, true);
        }
        xe5 xe5Var2 = new xe5(this, str, (byte) 11);
        this.f = xe5Var2;
        an.i3(xe5Var2, 300L);
    }

    @Override // un9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // un9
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

    @Override // un9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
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
        amb ambVar = (amb) qo9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        ambVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        np5 np5Var = this.r;
        bqd resourceProvider = np5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new yw4(fqd.k6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            ambVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new yw4(fqd.k6, resourceProvider), length, lowerCase.length() + length, 0);
            ambVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = np5Var.r;
        ambVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : np5Var.l0(np5Var.w) != null ? np5Var.l0(np5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        amb ambVar;
        if (i != 0) {
            int i2 = fqd.v6;
            np5 np5Var = this.r;
            mr5 mr5Var = new mr5(this.c, i2, 21, 0, 0, false, false, np5Var.getResourceProvider());
            mr5Var.setText(oo6.M0(np5Var.R ? 2131752042 : 2131752041, null));
            ambVar = mr5Var;
        } else {
            amb ambVar2 = new amb(this.c, 3);
            hrd.h(fqd.X5, null, ambVar2);
            ambVar = ambVar2;
        }
        ambVar.setLayoutParams(new co9(-1, -2));
        return new zm9(ambVar);
    }
}
