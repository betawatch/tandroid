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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rn8 extends e implements r28 {
    public final byte H;
    public boolean I;
    public final boolean J;
    public final boolean K;
    public final wx1 L;
    public byte M;
    public boolean N;
    public o8 O;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout P;
    public c8[] Q;
    public FrameLayout R;
    public e14 S;
    public ff6 T;
    public ImageView U;
    public pn8 V;
    public wb W;
    public View X;
    public final TextPaint Y;
    public final RectF Z;
    public Editable a;
    public final Paint a0;
    public final HashMap b;
    public qn8 b0;
    public final ArrayList c;
    public ArrayList d;
    public final fr e;
    public final s35 f;
    public boolean h;
    public byte n;
    public un9 r;
    public ra2 s;
    public FrameLayout w;
    public TextView x;
    public boolean y;

    /* JADX WARN: Multi-variable type inference failed */
    public rn8(int i, boolean z, boolean z2, wx1 wx1Var) {
        super(null);
        this.b = new HashMap();
        this.c = new ArrayList();
        this.d = null;
        this.e = new fr((byte) 5);
        this.f = new s35(new WeakReference(this), new qe8((byte) 9));
        this.h = false;
        this.n = (byte) 2;
        this.I = true;
        this.N = true;
        this.Y = new TextPaint(1);
        this.Z = new RectF();
        this.a0 = new Paint(1);
        this.L = wx1Var;
        this.H = i;
        this.J = z;
        this.K = z2;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        ArrayList arrayList;
        a aVar = this.actionBar;
        int i = d7c.b5;
        f8c.h(i, null, aVar);
        a aVar2 = this.actionBar;
        int i2 = d7c.d5;
        f8c.l(aVar2, 5, i2, null);
        f8c.l(this.actionBar, 1, i2, null);
        f8c.l(this.actionBar, 3, d7c.C5, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.actionBar.setActionBarMenuOnItemClick(new y46(this, (byte) 18));
        s6 z = this.actionBar.z();
        if (this.I) {
            z.a(2, R.drawable.outline_header_search).setContentDescription(uo6.M0(2131745398, null));
        }
        t7 a = z.a(0, R.drawable.ic_ab_other);
        a.setContentDescription(uo6.M0(2131754834, null));
        a.e(1, R.drawable.msg_openin, uo6.M0(2131747361, null));
        pn8 pn8Var = new pn8(this, context);
        this.V = pn8Var;
        f8c.h(i, null, pn8Var);
        this.fragmentView = this.V;
        this.actionBar.setTitle(uo6.M0(2131750364, null));
        un9 un9Var = new un9(context, null);
        this.r = un9Var;
        un9Var.setPadding(cn.M(6.0f), cn.M(4.0f), cn.M(6.0f), cn.M(54.0f));
        this.r.setClipToPadding(false);
        this.r.setHorizontalScrollBarEnabled(false);
        this.r.setVerticalScrollBarEnabled(false);
        this.r.setLayoutManager(new bi6(1, false));
        this.r.setDrawingCacheEnabled(false);
        this.V.addView(this.r, eff.e(-1, -1, 51));
        un9 un9Var2 = this.r;
        byte b = 9;
        ra2 ra2Var = new ra2(this, context, b);
        this.s = ra2Var;
        un9Var2.setAdapter(ra2Var);
        f8c.H(this.r, i, null);
        TextView textView = new TextView(context);
        this.x = textView;
        textView.setTextColor(-8355712);
        this.x.setTextSize(1, 20.0f);
        byte b2 = 17;
        this.x.setGravity(17);
        this.x.setVisibility(8);
        this.x.setText(uo6.M0(2131747749, null));
        this.V.addView(this.x, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        this.x.setOnTouchListener(new v72((byte) 14));
        FrameLayout frameLayout = new FrameLayout(context);
        this.w = frameLayout;
        frameLayout.setVisibility(8);
        this.V.addView(this.w, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        radialProgressView.setProgressColor(-11371101);
        this.w.addView(radialProgressView, eff.e(-2, -2, 17));
        View view = new View(context);
        this.X = view;
        view.setBackgroundResource(R.drawable.header_shadow_reverse);
        this.X.setTranslationY(cn.M(48.0f));
        this.V.addView(this.X, eff.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.R = frameLayout2;
        f8c.h(i, null, frameLayout2);
        this.R.setVisibility(4);
        this.R.setTranslationY(cn.M(48.0f));
        this.V.addView(this.R, eff.e(-1, 48, 83));
        this.R.setOnTouchListener(new v72((byte) 15));
        e14 e14Var = this.S;
        if (e14Var != null) {
            e14Var.q();
        }
        this.S = new e14(context, this.V, null, 1, false, null);
        this.S.setFilters(new InputFilter[]{new InputFilter.LengthFilter(cq7.w1(yuc.w0).J0())});
        this.S.setHint(uo6.M0(2131754447, null));
        r04 editText = this.S.getEditText();
        editText.setMaxLines(1);
        editText.setSingleLine(true);
        this.R.addView(this.S, eff.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
        Editable editable = this.a;
        if (editable != null) {
            this.S.setText(editable);
        }
        ff6 ff6Var = new ff6((byte) 7, context, this);
        this.T = ff6Var;
        ff6Var.setFocusable(true);
        this.T.setFocusableInTouchMode(true);
        this.T.setVisibility(4);
        this.T.setScaleX(0.2f);
        this.T.setScaleY(0.2f);
        this.T.setAlpha(0.0f);
        this.V.addView(this.T, eff.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
        this.U = new ImageView(context);
        this.U.setBackgroundDrawable(d7c.g0(cn.M(56.0f), d7c.v0(null, d7c.M5, false), d7c.v0(null, d7c.N5, false)));
        this.U.setImageResource(R.drawable.attach_send);
        this.U.setImportantForAccessibility(2);
        f8c.s(this.U, d7c.O5, null, PorterDuff.Mode.MULTIPLY);
        this.U.setScaleType(ImageView.ScaleType.CENTER);
        this.U.setOutlineProvider(new tk((byte) 6));
        this.T.addView(this.U, eff.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
        this.U.setOnClickListener(new tw6(this, b2));
        this.U.setOnLongClickListener(new av(this, b));
        float M = cn.M(12.0f);
        TextPaint textPaint = this.Y;
        textPaint.setTextSize(M);
        textPaint.setTypeface(cn.o());
        wb wbVar = new wb((byte) 25, context, this);
        this.W = wbVar;
        wbVar.setAlpha(0.0f);
        this.W.setScaleX(0.2f);
        this.W.setScaleY(0.2f);
        this.V.addView(this.W, eff.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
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

    @Override // r28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.s) {
            removeSelfFromStack(true);
        }
    }

    public final void g0(b17 b17Var) {
        byte b = 26;
        if (b17Var != null) {
            gp8 gp8Var = new gp8(0, b17Var, this.b, this.c, this.H, this.K, this.L, false);
            Editable text = this.S.getText();
            this.a = text;
            gp8Var.d = text;
            e14 e14Var = gp8Var.h0;
            if (e14Var != null) {
                e14Var.setText(text);
            }
            gp8Var.w0 = new jo4(this, b);
            gp8Var.r0(this.M, this.N);
            presentFragment(gp8Var);
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        boolean z = this.J;
        byte b2 = this.H;
        boolean z2 = this.K;
        if (!z) {
            gp8 gp8Var2 = new gp8(0, b17Var, hashMap, arrayList, b2, z2, this.L, false);
            Editable text2 = this.S.getText();
            this.a = text2;
            gp8Var2.d = text2;
            e14 e14Var2 = gp8Var2.h0;
            if (e14Var2 != null) {
                e14Var2.setText(text2);
            }
            gp8Var2.w0 = new on8(this, hashMap, arrayList, (byte) 0);
            gp8Var2.r0(this.M, this.N);
            presentFragment(gp8Var2);
            return;
        }
        op8 op8Var = new op8(hashMap, arrayList, b2, z2, this.L);
        Editable text3 = this.S.getText();
        this.a = text3;
        gp8 gp8Var3 = op8Var.a;
        if (gp8Var3 != null) {
            gp8Var3.d = text3;
            e14 e14Var3 = gp8Var3.h0;
            if (e14Var3 != null) {
                e14Var3.setText(text3);
            }
        }
        byte b3 = 1;
        on8 on8Var = new on8(this, hashMap, arrayList, b3);
        gp8Var3.w0 = on8Var;
        gp8 gp8Var4 = op8Var.b;
        gp8Var4.w0 = on8Var;
        gp8Var3.x0 = new mo4(op8Var, b);
        gp8Var4.x0 = new ap8(op8Var, b3);
        byte b4 = this.M;
        boolean z3 = this.N;
        gp8Var3.r0(b4, z3);
        gp8Var4.r0(b4, z3);
        presentFragment(op8Var);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new h8c(this.r, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (g8c) null, d7c.R9));
        return arrayList;
    }

    public final void h0(HashMap hashMap, ArrayList arrayList, boolean z, int i) {
        if (hashMap.isEmpty() || this.b0 == null || this.y) {
            return;
        }
        this.y = true;
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = hashMap.get(arrayList.get(i2));
            dpa dpaVar = new dpa();
            arrayList2.add(dpaVar);
            if (obj instanceof l17) {
                l17 l17Var = (l17) obj;
                String str = l17Var.h;
                if (str != null) {
                    dpaVar.c = str;
                } else {
                    dpaVar.c = l17Var.I;
                }
                dpaVar.e = l17Var.c;
                dpaVar.f = l17Var.g;
                dpaVar.k = l17Var.s;
                dpaVar.o = l17Var.b;
                CharSequence charSequence = l17Var.a;
                dpaVar.d = charSequence != null ? charSequence.toString() : null;
                dpaVar.i = l17Var.n;
                dpaVar.j = l17Var.r;
                dpaVar.h = l17Var.x;
            } else if (obj instanceof p17) {
                p17 p17Var = (p17) obj;
                String str2 = p17Var.h;
                if (str2 != null) {
                    dpaVar.c = str2;
                } else {
                    dpaVar.l = p17Var;
                }
                dpaVar.e = p17Var.c;
                dpaVar.f = p17Var.g;
                dpaVar.k = p17Var.s;
                CharSequence charSequence2 = p17Var.I;
                dpaVar.d = charSequence2 != null ? charSequence2.toString() : null;
                dpaVar.i = p17Var.n;
                dpaVar.j = p17Var.r;
                dpaVar.h = p17Var.x;
                TLRPC.BotInlineResult botInlineResult = p17Var.N;
                if (botInlineResult != null && p17Var.H) {
                    dpaVar.m = botInlineResult;
                    dpaVar.n = p17Var.O;
                }
                System.currentTimeMillis();
            }
        }
        this.b0.k(arrayList2);
    }

    public final void i0(boolean z) {
        if (z == (this.R.getTag() != null)) {
            return;
        }
        this.R.setTag(z ? 1 : null);
        if (this.S.getEditText().isFocused()) {
            cn.x1(this.S.getEditText());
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
        this.R.setTranslationY(z ? 0.0f : cn.M(48.0f));
        this.X.setTranslationY(z ? 0.0f : cn.M(48.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        e14 e14Var = this.S;
        if (e14Var == null || !e14Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        e14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        un9 un9Var = this.r;
        if (un9Var != null) {
            un9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ArrayList arrayList;
        v35 a = v35.a();
        ArrayList arrayList2 = a.c;
        s35 s35Var = this.f;
        if (!arrayList2.contains(s35Var)) {
            arrayList2.add(s35Var);
        }
        r35 r35Var = a.d;
        nn8 nn8Var = new nn8(this, 0 == true ? 1 : 0);
        fr frVar = this.e;
        frVar.q(r35Var, nn8Var);
        if (((r35) frVar.b) != null) {
            byte b = this.H;
            arrayList = (b == 1 || b == 2 || b == 10 || !this.I) ? (ArrayList) frVar.e : (ArrayList) frVar.d;
        } else {
            arrayList = null;
        }
        this.d = arrayList;
        this.h = arrayList == null;
        a.b(this.classGuid);
        v28.f(this.currentAccount).b(this, v28.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        e14 e14Var = this.S;
        if (e14Var != null) {
            e14Var.q();
        }
        v35.a().c(this.f);
        v28.f(this.currentAccount).n(this, v28.s);
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ra2 ra2Var = this.s;
        if (ra2Var != null) {
            ra2Var.f();
        }
        e14 e14Var = this.S;
        if (e14Var != null) {
            e14Var.v();
        }
        un9 un9Var = this.r;
        if (un9Var != null) {
            un9Var.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 7));
        }
    }
}
