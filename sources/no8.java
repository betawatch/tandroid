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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class no8 extends e implements a38 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final rx1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public b14 S;
    public af6 T;
    public ImageView U;
    public lo8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public mo8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final dr e;
    public final p35 f;
    public boolean h;
    public byte n;
    public oo9 r;
    public ma2 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public no8(int i, boolean z, boolean z2, rx1 rx1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new dr((byte) 5);
        this.f = new p35(new WeakReference(this), new lf8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = rx1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = ord.b5;
        qsd.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = ord.d5;
        qsd.l(aVar2, 5, i2, null);
        qsd.l(this.actionBar, 1, i2, null);
        qsd.l(this.actionBar, 3, ord.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new t46(this, (byte) 19));
        s6 y = this.actionBar.y();
        if (this.I) {
            y.a(2, R.drawable.outline_header_search).setContentDescription(qo6.M0(2131745398, null));
        }
        t7 a = y.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(qo6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, qo6.M0(2131747361, null));
        lo8 lo8Var = new lo8(this, context);
        this.V = lo8Var;
        qsd.h(i, null, lo8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(qo6.M0(2131750364, null));
        oo9 oo9Var = new oo9(context, null);
        this.r = oo9Var;
        oo9Var.setPadding(an.M(6.0f), an.M(4.0f), an.M(6.0f), an.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new xh6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, tzg.e(-1, -1, 51));
        oo9 oo9Var2 = this.r;
        byte b = 9;
        ma2 ma2Var = new ma2(this, context, b);
        this.s = ma2Var;
        oo9Var2.setAdapter(ma2Var);
        qsd.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        byte b2 = 17;
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(qo6.M0(2131747749, null));
        this.V.addView(this.x, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new q72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, tzg.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.X.setTranslationY(an.M(48.0f));
        this.V.addView(this.X, tzg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        qsd.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(an.M(48.0f));
        this.V.addView(this.R, tzg.e(-1, 48, 83));
        this.R.setOnTouchListener(new q72((byte) 15));
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.q();
        }
        this.S = new b14(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kq7.w1(mfe.w0).J0())});
        this.S.setHint(qo6.M0(2131754447, null));
        o04 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        af6 af6Var = new af6((byte) 7, context, this);
        this.T = af6Var;
        af6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, tzg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(ord.g0(an.M(56.0f), ord.v0(null, ord.M5, false), ord.v0(null, ord.N5, false)));
        this.U.setImageResource(R.drawable.attach_send);
        this.U.setImportantForAccessibility(2);
        qsd.s(this.U, ord.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new sk((byte) 6));
        this.T.addView(this.U, tzg.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new pw6(this, b2));
        this.U.setOnLongClickListener(new yu(this, b));
        float M = an.M(12.0f);
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(M);
        textPaint.setTypeface(an.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, tzg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
        if (this.H != 0) {
            this.S.setVisibility(8);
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

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.R9));
        return arrayList;
    }

    public final void h0(j17 j17Var) {
        if (j17Var != null) {
            bq8 bq8Var = new bq8(0, j17Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            bq8Var.d = text;
            b14 b14Var = bq8Var.h0;
            if (b14Var != null) {
                b14Var.setText(text);
            }
            bq8Var.w0 = new kc5(this, (byte) 17);
            bq8Var.s0(this.M, this.N);
            presentFragment(bq8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b = this.H;
        boolean z2 = this.K;
        if (!z) {
            bq8 bq8Var2 = new bq8(0, j17Var, hashMap, arrayList, b, z2, this.L, false);
            Editable text2 = this.S.getText();
            this.a = text2;
            bq8Var2.d = text2;
            b14 b14Var2 = bq8Var2.h0;
            if (b14Var2 != null) {
                b14Var2.setText(text2);
            }
            bq8Var2.w0 = new ko8(this, hashMap, arrayList, (byte) 0);
            bq8Var2.s0(this.M, this.N);
            presentFragment(bq8Var2);
            return;
        }
        jq8 jq8Var = new jq8(hashMap, arrayList, b, z2, this.L);
        Editable text3 = this.S.getText();
        this.a = text3;
        bq8 bq8Var3 = jq8Var.a;
        if (bq8Var3 != null) {
            bq8Var3.d = text3;
            b14 b14Var3 = bq8Var3.h0;
            if (b14Var3 != null) {
                b14Var3.setText(text3);
            }
        }
        ko8 ko8Var = new ko8(this, hashMap, arrayList, (byte) 1);
        bq8Var3.w0 = ko8Var;
        bq8 bq8Var4 = jq8Var.b;
        bq8Var4.w0 = ko8Var;
        bq8Var3.x0 = new zl8(jq8Var, (byte) 2);
        bq8Var4.x0 = new bl3((Object) jq8Var, (byte) 29);
        byte b2 = this.M;
        boolean z3 = this.N;
        bq8Var3.s0(b2, z3);
        bq8Var4.s0(b2, z3);
        presentFragment(jq8Var);
    }

    public final void i0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.b0 == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            vpa vpaVar = new vpa();
            arrayList2.add(vpaVar);
            if (obj instanceof t17) {
                t17 t17Var = (t17) obj;
                String str = t17Var.h;
                if (str != null) {
                    vpaVar.c = str;
                } else {
                    vpaVar.c = t17Var.I;
                }
                vpaVar.e = t17Var.c;
                vpaVar.f = t17Var.g;
                vpaVar.k = t17Var.s;
                vpaVar.o = t17Var.b;
                CharSequence charSequence = t17Var.a;
                vpaVar.d = charSequence != null ? charSequence.toString() : null;
                vpaVar.i = t17Var.n;
                vpaVar.j = t17Var.r;
                vpaVar.h = t17Var.x;
            } else if (obj instanceof x17) {
                x17 x17Var = (x17) obj;
                String str2 = x17Var.h;
                if (str2 != null) {
                    vpaVar.c = str2;
                } else {
                    vpaVar.l = x17Var;
                }
                vpaVar.e = x17Var.c;
                vpaVar.f = x17Var.g;
                vpaVar.k = x17Var.s;
                CharSequence charSequence2 = x17Var.I;
                vpaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                vpaVar.i = x17Var.n;
                vpaVar.j = x17Var.r;
                vpaVar.h = x17Var.x;
                TLRPC.BotInlineResult botInlineResult = x17Var.N;
                if (botInlineResult != null && x17Var.H) {
                    vpaVar.m = botInlineResult;
                    vpaVar.n = x17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.b0.h(arrayList2);
    }

    public final void j0(boolean z) {
        if (z == (this.R.getTag() != null)) {
            return;
        }
        this.R.setTag(z ? 1 : null);
        if (this.S.getEditText().isFocused()) {
            an.x1(this.S.getEditText());
        }
        this.S.m(true);
        FrameLayout frameLayout = this.R;
        if (z) {
            frameLayout.setVisibility(0);
            this.T.setVisibility(0);
        } else {
            frameLayout.setVisibility(4);
            this.T.setVisibility(4);
        }
        this.T.setScaleX(z ? 1.0f : 0.2f);
        this.T.setScaleY(z ? 1.0f : 0.2f);
        this.T.setAlpha(z ? 1.0f : 0.0f);
        this.W.setScaleX(z ? 1.0f : 0.2f);
        this.W.setScaleY(z ? 1.0f : 0.2f);
        this.W.setAlpha(z ? 1.0f : 0.0f);
        this.R.setTranslationY(z ? 0.0f : an.M(48.0f));
        this.X.setTranslationY(z ? 0.0f : an.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        b14 b14Var = this.S;
        if (b14Var == null || !b14Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        b14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        oo9 oo9Var = this.r;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        s35 a = s35.a();
        ArrayList arrayList2 = a.c;
        p35 p35Var = this.f;
        if (!arrayList2.contains(p35Var)) {
            arrayList2.add(p35Var);
        }
        o35 o35Var = a.d;
        jo8 jo8Var = new jo8(this, 0 == true ? 1 : 0);
        dr drVar = this.e;
        drVar.q(o35Var, jo8Var);
        if (((o35) drVar.b) != null) {
            byte b = this.H;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.I) ? (ArrayList) drVar.e : (ArrayList) drVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        e38.f(this.currentAccount).b(this, e38.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.q();
        }
        s35.a().c(this.f);
        e38.f(this.currentAccount).n(this, e38.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.s;
        if (ma2Var != null) {
            ma2Var.f();
        }
        b14 b14Var = this.S;
        if (b14Var != null) {
            b14Var.v();
        }
        oo9 oo9Var = this.r;
        if (oo9Var != null) {
            oo9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
