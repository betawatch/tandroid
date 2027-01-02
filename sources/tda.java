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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class tda extends FrameLayout implements fq7 {
    public static final /* synthetic */ int M = 0;
    public int H;
    public boolean I;
    public String J;
    public j1a K;
    public sda L;
    public final tw3[] a;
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
    public xcd x;
    public int y;

    public tda(Activity activity, ave aveVar) {
        super(activity);
        this.a = new tw3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            tw3[] tw3VarArr = this.a;
            if (i >= tw3VarArr.length) {
                tw3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            } else {
                tw3VarArr[i] = new tw3(this, activity, aveVar);
                addView(this.a[i], f2i.c(-1.0f, -1));
                i++;
            }
        }
    }

    public static void a(tw3 tw3Var, xcd xcdVar, String str) {
        ImageView imageView = (ImageView) tw3Var.c;
        vf0 vf0Var = (vf0) tw3Var.r;
        imageView.setImageResource(R.drawable.msg_link2);
        ((ImageView) tw3Var.c).setVisibility(0);
        ((FrameLayout) tw3Var.h).setVisibility(8);
        ((ImageView) tw3Var.s).setVisibility(0);
        String str2 = xcdVar.site_name;
        if (str2 == null) {
            str2 = xcdVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((nka) tw3Var.d).l(str2, false);
        String str3 = xcdVar.title;
        if (str3 == null || xcdVar.site_name == null) {
            str3 = xcdVar.description;
        }
        if (str3 == null) {
            String str4 = xcdVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((nka) tw3Var.e).l(str3, false);
        TLRPC.Photo photo = xcdVar.photo;
        if (photo != null) {
            qnc y = sc4.y(photo.sizes, jq7.q5, false, null, false);
            qnc y2 = sc4.y(xcdVar.photo.sizes, pm.M(40.0f), false, null, false);
            if (y != null) {
                vf0Var.setRoundRadius(pm.M(4.0f));
                vf0Var.i(1, 0L, vo5.f(y, xcdVar.photo), vo5.f(y2, xcdVar.photo), xcdVar, "50_50", "50_50_b", null);
                vf0Var.setVisibility(0);
            } else {
                vf0Var.setVisibility(8);
            }
        } else {
            vf0Var.setVisibility(8);
        }
        ((LinearLayout) tw3Var.b).setClickable(false);
    }

    public static void b(vf0 vf0Var, vp6 vp6Var) {
        if (vp6Var == null) {
            vf0Var.setVisibility(8);
            return;
        }
        int i = vp6Var.C;
        vf0Var.setVisibility(0);
        vf0Var.r();
        String str = vp6Var.c;
        if (str != null) {
            vf0Var.p(str, null, null);
            return;
        }
        if (vp6Var.I == null) {
            vf0Var.setImageDrawable(null);
            return;
        }
        if (vp6Var.b) {
            StringBuilder m = dja.m(i, "vthumb://", ":");
            m.append(vp6Var.I);
            vf0Var.p(m.toString(), null, null);
        } else {
            vf0Var.s(vp6Var.J, vp6Var.K, true);
            vf0Var.p("thumb://" + i + ":" + vp6Var.I, null, null);
        }
    }

    public final String c(tw3 tw3Var) {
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
                sb.append(md6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                sb.append(size2 == 1 ? pth.k(i2, longValue) : pth.r(i2, longValue));
            }
        }
        String a0 = md6.a0(null, null, 2131744962, sb.toString());
        nka nkaVar = (nka) tw3Var.e;
        return (arrayList.size() > 2 || nkaVar.getPaint().measureText(a0) > ((float) (nkaVar.getMeasuredWidth() <= 0 ? pm.q.x - pm.M(140.0f) : nkaVar.getMeasuredWidth()))) ? md6.G(arrayList.size(), "ShareSendToMany", new Object[0]) : a0;
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(l5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == jq7.y0 && this.x != null && i2 == this.c) {
            xj6 xj6Var = (xj6) objArr[0];
            for (int i3 = 0; i3 < xj6Var.m(); i3++) {
                xcd xcdVar = (xcd) xj6Var.n(i3);
                if (xcdVar != null && xcdVar.id == this.x.id) {
                    if (xcdVar instanceof idd) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            sda sdaVar = this.L;
                            if (sdaVar != null) {
                                ((oh3) sdaVar).e(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (xcdVar instanceof hdd) {
                        this.x = xcdVar;
                        ArrayList arrayList = this.s;
                        String str = arrayList.isEmpty() ? "" : TextUtils.join(" ", arrayList).toString();
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, xcdVar);
                        }
                        a(this.a[0], xcdVar, str);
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
        sda sdaVar;
        boolean z2;
        if (charSequence != null && charSequence.length() != 0) {
            try {
                Matcher matcher = pm.S.matcher(charSequence);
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
                    xcd xcdVar = (xcd) this.w.get(str);
                    tw3[] tw3VarArr = this.a;
                    if (xcdVar != null) {
                        this.x = xcdVar;
                        a(tw3VarArr[0], xcdVar, str);
                    } else {
                        tw3 tw3Var = tw3VarArr[0];
                        ((ImageView) tw3Var.c).setImageResource(R.drawable.msg_link2);
                        ((ImageView) tw3Var.c).setVisibility(0);
                        ((FrameLayout) tw3Var.h).setVisibility(8);
                        ((vf0) tw3Var.r).setVisibility(8);
                        ((ImageView) tw3Var.s).setVisibility(0);
                        ((nka) tw3Var.d).l(md6.M0(2131750351, null), false);
                        ((nka) tw3Var.e).l(str == null ? "" : str, false);
                        ((LinearLayout) tw3Var.b).setClickable(false);
                        d();
                        if (str != null && !str.isEmpty()) {
                            vce vceVar = new vce();
                            vceVar.message = str;
                            int i2 = this.H + 1;
                            this.H = i2;
                            this.y = ConnectionsManager.getInstance(l5.a(this.c).a).sendRequest(vceVar, new gc7((Object) this, i2, (Object) str, (byte) 12));
                        }
                    }
                    tw3 tw3Var2 = tw3VarArr[0];
                    String str3 = this.J;
                    if (str3 != null) {
                        ((nka) tw3Var2.f).l(str3, false);
                    }
                    byte b2 = this.b;
                    if (b == b2 || (sdaVar = this.L) == null) {
                        return;
                    }
                    ((oh3) sdaVar).e(b2);
                    return;
                }
            }
            d();
            this.x = null;
            if (this.b == 0) {
                this.b = (byte) 0;
                sda sdaVar2 = this.L;
                if (sdaVar2 != null) {
                    ((oh3) sdaVar2).e(0);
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

    public final vf0 f(int i) {
        vf0[] vf0VarArr;
        if (this.b != 1 || (vf0VarArr = (vf0[]) this.a[0].n) == null || i < 0 || i >= vf0VarArr.length || vf0VarArr[i].getVisibility() != 0) {
            return null;
        }
        return vf0VarArr[i];
    }

    public final void g(int i) {
        h(i);
        this.d = yhf.h(l5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public xcd getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = jq7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                jq7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            jq7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            jq7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        sda sdaVar;
        h(i);
        this.d = yhf.h(l5.a(i).a).e();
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
        tw3[] tw3VarArr = this.a;
        tw3 tw3Var = tw3VarArr[0];
        ImageView imageView = (ImageView) tw3Var.c;
        nka nkaVar = (nka) tw3Var.e;
        vf0[] vf0VarArr = (vf0[]) tw3Var.n;
        nka nkaVar2 = (nka) tw3Var.d;
        imageView.setImageResource(R.drawable.filled_forward);
        ((ImageView) tw3Var.c).setVisibility(0);
        ((vf0) tw3Var.r).setVisibility(8);
        ((FrameLayout) tw3Var.h).setVisibility(0);
        ((ImageView) tw3Var.s).setVisibility(8);
        ((LinearLayout) tw3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            nkaVar2.l("", false);
            nkaVar.l("", false);
            for (vf0 vf0Var : vf0VarArr) {
                vf0Var.setVisibility(8);
            }
        } else {
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                if (((vp6) obj).b) {
                    i2++;
                } else {
                    i3++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                nkaVar2.l(md6.M0(((vp6) arrayList2.get(0)).b ? 2131744956 : 2131744967, null), false);
            } else if (i2 == 0) {
                nkaVar2.l(md6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i3 == 0) {
                nkaVar2.l(md6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                nkaVar2.l(md6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            nkaVar.l(c(tw3Var), false);
            b(vf0VarArr[0], arrayList2.size() > 0 ? (vp6) arrayList2.get(0) : null);
            b(vf0VarArr[1], arrayList2.size() > 1 ? (vp6) arrayList2.get(1) : null);
            b(vf0VarArr[2], arrayList2.size() > 2 ? (vp6) arrayList2.get(2) : null);
        }
        tw3 tw3Var2 = tw3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((nka) tw3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b == b2 || (sdaVar = this.L) == null) {
            return;
        }
        ((oh3) sdaVar).e(b2);
    }

    public final void j() {
        j1a j1aVar = this.K;
        if (j1aVar != null) {
            pm.r(j1aVar);
            this.K = null;
        }
        this.I = false;
        for (tw3 tw3Var : this.a) {
            nka nkaVar = (nka) tw3Var.e;
            nkaVar.setAlpha(1.0f);
            nkaVar.setScaleX(1.0f);
            nkaVar.setScaleY(1.0f);
            ((nka) tw3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        tw3[] tw3VarArr = this.a;
        tw3 tw3Var = tw3VarArr[0];
        tw3 tw3Var2 = tw3VarArr[1];
        tw3VarArr[0] = tw3Var2;
        tw3VarArr[1] = tw3Var;
        tw3Var2.getClass();
        tw3VarArr[0].setVisibility(0);
        tw3VarArr[0].setScaleX(0.8f);
        tw3VarArr[0].setScaleY(0.8f);
        tw3VarArr[0].setAlpha(0.0f);
        tw3VarArr[0].setTranslationY(pm.M(20.0f));
        ViewPropertyAnimator translationY = tw3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        q33 q33Var = q33.h;
        qm8.u(translationY, q33Var, 320L);
        tw3 tw3Var3 = tw3VarArr[1];
        tw3Var3.getClass();
        tw3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pm.M(20.0f)).setInterpolator(q33Var).setDuration(320L).withEndAction(new j1a(tw3Var3, (byte) 15)).start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jq7.f(this.c).b(this, jq7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jq7.f(this.c).n(this, jq7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (tw3 tw3Var : this.a) {
            ((LinearLayout) tw3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(sda sdaVar) {
        this.L = sdaVar;
    }
}
