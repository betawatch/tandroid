// default package

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class gh5 extends lc9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ji4 f;
    public String h;
    public int n;
    public final /* synthetic */ hh5 r;

    public gh5(hh5 hh5Var, Context context) {
        this.r = hh5Var;
        this.c = context;
        C(true);
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return d(pd9Var.b()) == 0;
    }

    public final void E(String str) {
        hh5 hh5Var = this.r;
        if (hh5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            mc9 mc9Var = hh5Var.d;
            if (isEmpty) {
                mc9Var.setBackground(null);
            } else {
                vub.h(xtb.d6, hh5Var.getResourceProvider(), mc9Var);
            }
        }
        if (this.n != 0) {
            hh5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ji4 ji4Var = this.f;
        if (ji4Var != null) {
            ol.r(ji4Var);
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
        t8b t8bVar = hh5Var.b;
        if (isEmpty2) {
            t8bVar.setVisibility(8);
            hh5Var.b.e(false, true);
            return;
        }
        int visibility = t8bVar.getVisibility();
        t8b t8bVar2 = hh5Var.b;
        if (visibility != 0) {
            t8bVar2.setVisibility(0);
            hh5Var.b.e(true, false);
        } else {
            t8bVar2.e(true, true);
        }
        ji4 ji4Var2 = new ji4(this, str, (byte) 28);
        this.f = ji4Var2;
        ol.e3(ji4Var2, 300L);
    }

    @Override // sc9
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty() ? 1 : 0);
    }

    @Override // sc9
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

    @Override // sc9
    public final int d(int i) {
        return this.d.size() == i ? 1 : 0;
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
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
        k9b k9bVar = (k9b) pd9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        k9bVar.d(tL_messages_stickerSet, i != arrayList.size() - 1, !z);
        String str = this.h;
        String lowerCase = str != null ? str.toLowerCase(Locale.ROOT) : "";
        hh5 hh5Var = this.r;
        stb resourceProvider = hh5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str2 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str2.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new ar4(xtb.q6, resourceProvider), indexOf, lowerCase.length() + indexOf, 0);
            k9bVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(lowerCase);
        if (indexOf2 != -1) {
            String str3 = stickerSet.emojis ? "t.me/addemoji/" : "t.me/addstickers/";
            int length = str3.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str3 + stickerSet.short_name);
            spannableString2.setSpan(new ar4(xtb.q6, resourceProvider), length, lowerCase.length() + length, 0);
            k9bVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = hh5Var.r;
        k9bVar.b(tL_messages_stickerSet.set.id == (tL_messages_stickerSet2 != null ? tL_messages_stickerSet2.set.id : hh5Var.d0(hh5Var.w) != null ? hh5Var.d0(hh5Var.w).id : 0L), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        k9b k9bVar;
        if (i != 0) {
            int i2 = xtb.B6;
            hh5 hh5Var = this.r;
            gj5 gj5Var = new gj5(this.c, i2, 21, 0, 0, false, false, hh5Var.getResourceProvider());
            gj5Var.setText(pf6.M0(hh5Var.O ? 2131752076 : 2131752075, null));
            k9bVar = gj5Var;
        } else {
            k9b k9bVar2 = new k9b(this.c, 3);
            vub.h(xtb.d6, null, k9bVar2);
            k9bVar = k9bVar2;
        }
        k9bVar.setLayoutParams(new bd9(-1, -2));
        return new wb9(k9bVar);
    }
}
