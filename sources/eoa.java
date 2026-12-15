// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class eoa extends FrameLayout implements qv7 {
    public static final /* synthetic */ int J = 0;
    public int E;
    public boolean F;
    public String G;
    public bfa H;
    public doa I;
    public final bz3[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public TLRPC.WebPage x;
    public int y;

    public eoa(Activity activity, cyb cybVar) {
        super(activity);
        this.a = new bz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            bz3[] bz3VarArr = this.a;
            if (i >= bz3VarArr.length) {
                bz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                bz3VarArr[i] = new bz3(this, activity, cybVar);
                addView(this.a[i], l3f.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(bz3 bz3Var, TLRPC.WebPage webPage, String str) {
        ImageView imageView = (ImageView) bz3Var.c;
        mf0 mf0Var = (mf0) bz3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) bz3Var.c).setVisibility(0);
        ((FrameLayout) bz3Var.h).setVisibility(8);
        ((ImageView) bz3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((yva) bz3Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((yva) bz3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = xf4.x(photo.sizes, uv7.q5, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.h(1, 0L, vt5.f(x, webPage.photo), vt5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                mf0Var.setVisibility(0);
            } else {
                mf0Var.setVisibility(8);
            }
        } else {
            mf0Var.setVisibility(8);
        }
        ((LinearLayout) bz3Var.b).setClickable(false);
    }

    public static void b(mf0 mf0Var, wu6 wu6Var) {
        if (wu6Var == null) {
            mf0Var.setVisibility(8);
            return;
        }
        int i = wu6Var.C;
        mf0Var.setVisibility(0);
        mf0Var.r();
        String str = wu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, null);
            return;
        }
        if (wu6Var.I == null) {
            mf0Var.setImageDrawable(null);
            return;
        }
        if (wu6Var.b) {
            StringBuilder l = ss9.l(i, "vthumb://", ":");
            l.append(wu6Var.I);
            mf0Var.p(l.toString(), null, null);
        } else {
            mf0Var.s(wu6Var.J, wu6Var.K, true);
            mf0Var.p("thumb://" + i + ":" + wu6Var.I, null, null);
        }
    }

    public final String c(bz3 bz3Var) {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(ki6.M0(2131745541, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? si3.k(i2, longValue) : si3.r(i2, longValue));
            }
        }
        String a0 = ki6.a0(null, null, 2131745073, sb.toString());
        yva yvaVar = (yva) bz3Var.e;
        return (arrayList.size() > 2 || yvaVar.getPaint().measureText(a0) > ((float) (yvaVar.getMeasuredWidth() <= 0 ? bm.q.x - bm.M(140.0f) : yvaVar.getMeasuredWidth()))) ? ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == uv7.y0 && this.x != null && i2 == this.c) {
            wo6 wo6Var = (wo6) objArr[0];
            for (int i3 = 0; i3 < wo6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wo6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            doa doaVar = this.I;
                            if (doaVar != null) {
                                ((tj3) doaVar).f(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(CharSequence charSequence, boolean z) {
        ArrayList arrayList;
        doa doaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = bm.S.matcher(charSequence);
                arrayList = null;
                while (matcher.find()) {
                    try {
                        if (matcher.start() <= 0 || charSequence.charAt(matcher.start() - 1) != '@') {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(charSequence.subSequence(matcher.start(), matcher.end()));
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
            ArrayList arrayList2 = this.s;
            if (!z) {
                if (arrayList != null) {
                    if (arrayList.size() == arrayList2.size()) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            if (TextUtils.equals((CharSequence) arrayList.get(i), (CharSequence) arrayList2.get(i))) {
                            }
                        }
                        z2 = true;
                    }
                    z2 = false;
                    break;
                }
                z2 = arrayList2.isEmpty();
                if (z2) {
                    return;
                }
            }
            arrayList2.clear();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                if (!arrayList.isEmpty()) {
                    String str = TextUtils.join(" ", arrayList).toString();
                    if (!this.n) {
                        String str2 = this.r;
                        if (str2 != null && str2.equals(str)) {
                            return;
                        }
                        this.n = true;
                        this.r = null;
                    }
                    byte b = this.b;
                    boolean z3 = (b == 2 || b == 0) ? false : true;
                    if (b != 2) {
                        this.b = (byte) 2;
                    }
                    if (z3) {
                        k();
                    }
                    TLRPC.WebPage webPage = (TLRPC.WebPage) this.w.get(str);
                    bz3[] bz3VarArr = this.a;
                    if (webPage != null) {
                        this.x = webPage;
                        a(bz3VarArr[0], webPage, str);
                    } else {
                        bz3 bz3Var = bz3VarArr[0];
                        ((ImageView) bz3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) bz3Var.c).setVisibility(0);
                        ((FrameLayout) bz3Var.h).setVisibility(8);
                        ((mf0) bz3Var.r).setVisibility(8);
                        ((ImageView) bz3Var.s).setVisibility(0);
                        ((yva) bz3Var.d).l(ki6.M0(2131750422, null), false);
                        ((yva) bz3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) bz3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                            getwebpagepreview.message = str;
                            int i2 = this.E + 1;
                            this.E = i2;
                            this.y = ConnectionsManager.getInstance(k5.a(this.c).a).sendRequest(getwebpagepreview, new zh7((Object) this, i2, (Object) str, (byte) 14));
                        }
                    }
                    bz3 bz3Var2 = bz3VarArr[0];
                    String str3 = this.G;
                    if (str3 != null) {
                        ((yva) bz3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (doaVar = this.I) == null) {
                        return;
                    }
                    ((tj3) doaVar).f(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                doa doaVar2 = this.I;
                if (doaVar2 != null) {
                    ((tj3) doaVar2).f(0);
                    return;
                }
                return;
            }
            return;
        }
        arrayList = null;
        ArrayList arrayList22 = this.s;
        if (!z) {
        }
        arrayList22.clear();
        if (arrayList != null) {
        }
        d();
        this.x = null;
        if (this.b == 0) {
        }
    }

    public final mf0 f(int i) {
        mf0[] mf0VarArr;
        if (this.b != 1 || (mf0VarArr = (mf0[]) this.a[0].n) == null || i < 0 || i >= mf0VarArr.length || mf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return mf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = ilc.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = uv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                uv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            uv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            uv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        doa doaVar;
        h(i);
        this.d = ilc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        boolean z = (b == 1 || b == 0) ? false : true;
        this.b = (byte) 1;
        if (z) {
            k();
        }
        bz3[] bz3VarArr = this.a;
        bz3 bz3Var = bz3VarArr[0];
        ImageView imageView = (ImageView) bz3Var.c;
        yva yvaVar = (yva) bz3Var.e;
        mf0[] mf0VarArr = (mf0[]) bz3Var.n;
        yva yvaVar2 = (yva) bz3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) bz3Var.c).setVisibility(0);
        ((mf0) bz3Var.r).setVisibility(8);
        ((FrameLayout) bz3Var.h).setVisibility(0);
        ((ImageView) bz3Var.s).setVisibility(8);
        ((LinearLayout) bz3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            yvaVar2.l("", false);
            yvaVar.l("", false);
            for (mf0 mf0Var : mf0VarArr) {
                mf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((wu6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                yvaVar2.l(ki6.M0(((wu6) arrayList2.get(0)).b ? 2131745067 : 2131745078, null), false);
            } else if (i2 == 0) {
                yvaVar2.l(ki6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                yvaVar2.l(ki6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                yvaVar2.l(ki6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            yvaVar.l(c(bz3Var), false);
            b(mf0VarArr[0], arrayList2.size() > 0 ? (wu6) arrayList2.get(0) : null);
            b(mf0VarArr[1], arrayList2.size() > 1 ? (wu6) arrayList2.get(1) : null);
            b(mf0VarArr[2], arrayList2.size() > 2 ? (wu6) arrayList2.get(2) : null);
        }
        bz3 bz3Var2 = bz3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((yva) bz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (doaVar = this.I) == null) {
            return;
        }
        ((tj3) doaVar).f(b2);
    }

    public final void j() {
        bfa bfaVar = this.H;
        if (bfaVar != null) {
            bm.r(bfaVar);
            this.H = null;
        }
        this.F = false;
        for (bz3 bz3Var : this.a) {
            yva yvaVar = (yva) bz3Var.e;
            yvaVar.setAlpha(1.0f);
            yvaVar.setScaleX(1.0f);
            yvaVar.setScaleY(1.0f);
            ((yva) bz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        bz3[] bz3VarArr = this.a;
        bz3 bz3Var = bz3VarArr[0];
        bz3 bz3Var2 = bz3VarArr[1];
        bz3VarArr[0] = bz3Var2;
        bz3VarArr[1] = bz3Var;
        bz3Var2.getClass();
        bz3VarArr[0].setVisibility(0);
        bz3VarArr[0].setScaleX(0.8f);
        bz3VarArr[0].setScaleY(0.8f);
        bz3VarArr[0].setAlpha(0.0f);
        bz3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = bz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        f73 f73Var = f73.h;
        ft8.u(translationY, f73Var, 320L);
        bz3 bz3Var3 = bz3VarArr[1];
        bz3Var3.getClass();
        bz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(f73Var).setDuration(320L).withEndAction(new bfa(bz3Var3, (byte) 6)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uv7.f(this.c).b(this, uv7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uv7.f(this.c).n(this, uv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (bz3 bz3Var : this.a) {
            ((LinearLayout) bz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(doa doaVar) {
        this.I = doaVar;
    }
}
