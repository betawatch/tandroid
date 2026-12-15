// default package

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ng8 extends e implements ov7 {
    public final byte E;
    public boolean F;
    public final boolean G;
    public final boolean H;
    public final gw1 I;
    public byte J;
    public boolean K;
    public o8 L;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout M;
    public c8[] N;
    public FrameLayout O;
    public mx3 P;
    public t86 Q;
    public ImageView R;
    public lg8 S;
    public wb T;
    public View U;
    public final TextPaint V;
    public final RectF W;
    public final Paint X;
    public mg8 Y;
    public Editable a;
    public final HashMap b;
    public final ArrayList c;
    public ArrayList d;
    public final eq e;
    public final ny4 f;
    public boolean h;
    public byte n;
    public eg9 r;
    public t82 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public ng8(int i, boolean z, boolean z2, gw1 gw1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new eq((byte) 4);
        this.f = new ny4(new WeakReference(this), new jd8((byte) 4));
        this.h = false;
        this.n = (byte) 2;
        this.F = true;
        this.K = true;
        this.V = new TextPaint(1);
        this.W = new RectF();
        this.X = new Paint(1);
        this.I = gw1Var;
        this.E = i;
        this.G = z;
        this.H = z2;
    }

    public final void a0(ju6 ju6Var) {
        byte b = 27;
        if (ju6Var != null) {
            ai8 ai8Var = new ai8(0, ju6Var, this.b, this.c, this.E, this.H, this.I, false);
            Editable text = this.P.getText();
            this.a = text;
            ai8Var.d = text;
            mx3 mx3Var = ai8Var.e0;
            if (mx3Var != null) {
                mx3Var.setText(text);
            }
            ai8Var.t0 = new pd3(this, b);
            ai8Var.l0(this.J, this.K);
            presentFragment(ai8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.G;
        byte b2 = this.E;
        boolean z2 = this.H;
        if (!z) {
            ai8 ai8Var2 = new ai8(0, ju6Var, hashMap, arrayList, b2, z2, this.I, false);
            Editable text2 = this.P.getText();
            this.a = text2;
            ai8Var2.d = text2;
            mx3 mx3Var2 = ai8Var2.e0;
            if (mx3Var2 != null) {
                mx3Var2.setText(text2);
            }
            ai8Var2.t0 = new kg8(this, hashMap, arrayList, (byte) 0);
            ai8Var2.l0(this.J, this.K);
            presentFragment(ai8Var2);
            return;
        }
        ii8 ii8Var = new ii8(hashMap, arrayList, b2, z2, this.I);
        Editable text3 = this.P.getText();
        this.a = text3;
        ai8 ai8Var3 = ii8Var.a;
        if (ai8Var3 != null) {
            ai8Var3.d = text3;
            mx3 mx3Var3 = ai8Var3.e0;
            if (mx3Var3 != null) {
                mx3Var3.setText(text3);
            }
        }
        kg8 kg8Var = new kg8(this, hashMap, arrayList, (byte) 1);
        ai8Var3.t0 = kg8Var;
        ai8 ai8Var4 = ii8Var.b;
        ai8Var4.t0 = kg8Var;
        ai8Var3.u0 = new xl4(ii8Var, b);
        ai8Var4.u0 = new yl4((Object) ii8Var, (byte) 26);
        byte b3 = this.J;
        boolean z3 = this.K;
        ai8Var3.l0(b3, z3);
        ai8Var4.l0(b3, z3);
        presentFragment(ii8Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.X9));
    }

    public final void b0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.Y == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            qga qgaVar = new qga();
            arrayList2.add(qgaVar);
            if (obj instanceof uu6) {
                uu6 uu6Var = (uu6) obj;
                String str = uu6Var.h;
                if (str != null) {
                    qgaVar.c = str;
                } else {
                    qgaVar.c = uu6Var.I;
                }
                qgaVar.e = uu6Var.c;
                qgaVar.f = uu6Var.g;
                qgaVar.k = uu6Var.s;
                qgaVar.o = uu6Var.b;
                CharSequence charSequence = uu6Var.a;
                qgaVar.d = charSequence != null ? charSequence.toString() : null;
                qgaVar.i = uu6Var.n;
                qgaVar.j = uu6Var.r;
                qgaVar.h = uu6Var.x;
            } else if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                String str2 = yu6Var.h;
                if (str2 != null) {
                    qgaVar.c = str2;
                } else {
                    qgaVar.l = yu6Var;
                }
                qgaVar.e = yu6Var.c;
                qgaVar.f = yu6Var.g;
                qgaVar.k = yu6Var.s;
                CharSequence charSequence2 = yu6Var.I;
                qgaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                qgaVar.i = yu6Var.n;
                qgaVar.j = yu6Var.r;
                qgaVar.h = yu6Var.x;
                TLRPC.BotInlineResult botInlineResult = yu6Var.N;
                if (botInlineResult != null && yu6Var.H) {
                    qgaVar.m = botInlineResult;
                    qgaVar.n = yu6Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.Y.f(arrayList2);
    }

    public final void c0(boolean z) {
        if (z == (this.O.getTag() != null)) {
            return;
        }
        this.O.setTag(z ? 1 : null);
        if (this.P.getEditText().isFocused()) {
            bm.w1(this.P.getEditText());
        }
        this.P.m(true);
        FrameLayout frameLayout = this.O;
        if (z) {
            frameLayout.setVisibility(0);
            this.Q.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.Q.setVisibility(4);
        }
        this.Q.setScaleX(z ? 1.0f : 0.2f);
        this.Q.setScaleY(z ? 1.0f : 0.2f);
        this.Q.setAlpha(z ? 1.0f : 0.0f);
        this.T.setScaleX(z ? 1.0f : 0.2f);
        this.T.setScaleY(z ? 1.0f : 0.2f);
        this.T.setAlpha(z ? 1.0f : 0.0f);
        this.O.setTranslationY(z ? 0.0f : bm.M(48.0f));
        this.U.setTranslationY(z ? 0.0f : bm.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = eyb.b5;
        gzb.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = eyb.d5;
        gzb.l(aVar2, 5, i2, null);
        gzb.l(this.actionBar, 1, i2, null);
        gzb.l(this.actionBar, 3, eyb.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new oy5(this, (byte) 18));
        s6 x = this.actionBar.x();
        if (this.F) {
            x.a(2, R.drawable.outline_header_search).setContentDescription(ii6.M0(2131745476, null));
        }
        t7 a = x.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(ii6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, ii6.M0(2131747438, null));
        lg8 lg8Var = new lg8(this, context);
        this.S = lg8Var;
        gzb.h(i, null, lg8Var);
        this.fragmentView = this.S;
        this.actionBar.setTitle(ii6.M0(2131750435, null));
        eg9 eg9Var = new eg9(context, null);
        this.r = eg9Var;
        eg9Var.setPadding(bm.M(6.0f), bm.M(4.0f), bm.M(6.0f), bm.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new ob6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.S.addView(this.r, j3f.e(-1, -1, 51));
        eg9 eg9Var2 = this.r;
        t82 t82Var = new t82(this, context, (byte) 9);
        this.s = t82Var;
        eg9Var2.setAdapter(t82Var);
        gzb.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        this.x.setGravity(17);
        byte b = 8;
        this.x.setVisibility(8);
        this.x.setText(ii6.M0(2131747826, null));
        this.S.addView(this.x, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        byte b2 = 14;
        this.x.setOnTouchListener(new y52((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.S.addView(this.w, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, j3f.e(-2, -2, 17));
        View view = new View(context);
        this.U = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.U.setTranslationY(bm.M(48.0f));
        this.S.addView(this.U, j3f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.O = frameLayout2;
        gzb.h(i, null, frameLayout2);
        this.O.setVisibility(4);
        this.O.setTranslationY(bm.M(48.0f));
        this.S.addView(this.O, j3f.e(-1, 48, 83));
        this.O.setOnTouchListener(new y52((byte) 15));
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.q();
        }
        this.P = new mx3(context, this.S, null, 1, false, null);
        this.P.setFilters(new InputFilter[]{new InputFilter.LengthFilter(mj7.s1(glc.t0).H0())});
        this.P.setHint(ii6.M0(2131754447, null));
        yw3 editText = this.P.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.O.addView(this.P, j3f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.P.setText(editable);
        }
        t86 t86Var = new t86((byte) 7, context, this);
        this.Q = t86Var;
        t86Var.setFocusable(true);
        this.Q.setFocusableInTouchMode(true);
        this.Q.setVisibility(4);
        this.Q.setScaleX(0.2f);
        this.Q.setScaleY(0.2f);
        this.Q.setAlpha(0.0f);
        this.S.addView(this.Q, j3f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.R = new ImageView(context);
        this.R.setBackgroundDrawable(eyb.f0(bm.M(56.0f), eyb.v0(null, eyb.M5, false), eyb.v0(null, eyb.N5, false)));
        this.R.setImageResource(R.drawable.attach_send);
        this.R.setImportantForAccessibility(2);
        gzb.s(this.R, eyb.O5, null, PorterDuff.Mode.MULTIPLY);
        this.R.setScaleType(ImageView.ScaleType.CENTER);
        this.R.setOutlineProvider(new sj(b));
        this.Q.addView(this.R, j3f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.R.setOnClickListener(new ec7(this, b2));
        this.R.setOnLongClickListener(new yt(this, b));
        float M = bm.M(12.0f);
        TextPaint textPaint = this.V;
        textPaint.setTextSize(M);
        textPaint.setTypeface(bm.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.T = wbVar;
        wbVar.setAlpha(0.0f);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.S.addView(this.T, j3f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.E != 0) {
            this.P.setVisibility(8);
        }
        if (this.h && ((arrayList = this.d) == null || arrayList.isEmpty())) {
            this.w.setVisibility(0);
            this.r.setEmptyView(null);
        } else {
            this.w.setVisibility(8);
            this.r.setEmptyView(this.x);
        }
        return this.fragmentView;
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new izb(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (hzb) null, eyb.R9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        mx3 mx3Var = this.P;
        if (mx3Var == null || !mx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        mx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        eg9 eg9Var = this.r;
        if (eg9Var != null) {
            eg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        qy4 a = qy4.a();
        ArrayList arrayList2 = a.c;
        ny4 ny4Var = this.f;
        if (!arrayList2.contains(ny4Var)) {
            arrayList2.add(ny4Var);
        }
        my4 my4Var = a.d;
        jg8 jg8Var = new jg8(this, 0 == true ? 1 : 0);
        eq eqVar = this.e;
        eqVar.q(my4Var, jg8Var);
        if (((my4) eqVar.b) != null) {
            byte b = this.E;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.F) ? (ArrayList) eqVar.e : (ArrayList) eqVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        sv7.f(this.currentAccount).b(this, sv7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.q();
        }
        qy4.a().c(this.f);
        sv7.f(this.currentAccount).n(this, sv7.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        t82 t82Var = this.s;
        if (t82Var != null) {
            t82Var.f();
        }
        mx3 mx3Var = this.P;
        if (mx3Var != null) {
            mx3Var.v();
        }
        eg9 eg9Var = this.r;
        if (eg9Var != null) {
            eg9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
