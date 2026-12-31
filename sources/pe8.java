// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class pe8 extends e implements ss7 {
    public final int A0;
    public final ie8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final ur6 N;
    public rb9 O;
    public st P;
    public me8 Q;
    public r5b R;
    public yl2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final wu1 Y;
    public vc9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public ju5 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public jw3 h0;
    public ImageView i0;
    public le8 j0;
    public byte k0;
    public final TextPaint l0;
    public final RectF m0;
    public final ArrayList n;
    public final Paint n0;
    public AnimatorSet o0;
    public boolean p0;
    public o8 q0;
    public boolean r;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout r0;
    public boolean s;
    public c8[] s0;
    public String t0;
    public boolean u0;
    public final boolean v0;
    public String w;
    public ne8 w0;
    public String x;
    public oe8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public pe8(int i, ur6 ur6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, wu1 wu1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.M = true;
        this.V = 100;
        this.k0 = (byte) 3;
        this.l0 = new TextPaint(1);
        this.m0 = new RectF();
        this.n0 = new Paint(1);
        this.u0 = true;
        this.B0 = new ie8(this);
        this.N = ur6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = wu1Var;
        this.I = z;
        this.v0 = z2;
        if (ur6Var == null) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("web_recent_search", 0);
            int i3 = sharedPreferences.getInt("count", 0);
            for (int i4 = 0; i4 < i3; i4++) {
                String string = sharedPreferences.getString("recent" + i4, null);
                if (string == null) {
                    break;
                }
                this.n.add(string);
            }
        }
        if (z2) {
            this.y0 = ave.dh;
            this.z0 = ave.Qg;
            this.A0 = ave.Rg;
        } else {
            this.y0 = ave.b5;
            this.z0 = ave.d5;
            this.A0 = ave.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        bwe.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        bwe.l(aVar2, 5, i2, null);
        bwe.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        bwe.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        ur6 ur6Var = this.N;
        if (ur6Var != null) {
            this.actionBar.setTitle(ur6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(rf6.M0(2131745290, null));
        } else if (z) {
            this.actionBar.setTitle(rf6.M0(2131745293, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new uv5(this, (byte) 25));
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new je8(this, b));
            this.U = a.e(1, R.drawable.msg_list, rf6.M0(2131744868, null));
            a.e(2, R.drawable.msg_openin, rf6.M0(2131747328, null));
        }
        if (ur6Var == null) {
            t7 a2 = this.actionBar.y().a(0, R.drawable.outline_header_search);
            a2.O();
            a2.L = new wn0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            bwe.X(searchField, i2, null);
            bwe.v(searchField, i2, null);
            bwe.D(searchField, ave.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(rf6.M0(2131745290, null));
            } else if (z) {
                this.T.setSearchFieldHint(rf6.M0(2131745293, null));
            }
        }
        le8 le8Var = new le8(this, context);
        this.j0 = le8Var;
        bwe.h(i, null, le8Var);
        this.fragmentView = this.j0;
        rb9 rb9Var = new rb9(context, null);
        this.O = rb9Var;
        rb9Var.setPadding(pm.M(2.0f), pm.M(2.0f), pm.M(2.0f), pm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        rb9 rb9Var2 = this.O;
        me8 me8Var = new me8(4);
        this.Q = me8Var;
        rb9Var2.setLayoutManager(me8Var);
        this.Q.O = new rv(this, (byte) 16);
        this.j0.addView(this.O, g2i.e(-1, -1, 51));
        rb9 rb9Var3 = this.O;
        byte b3 = 20;
        st stVar = new st(b3, context, this);
        this.P = stVar;
        rb9Var3.setAdapter(stVar);
        bwe.H(this.O, i, null);
        this.O.setOnItemClickListener(new si4(this, b3));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new he8(this, b2));
        }
        vc9 vc9Var = new vc9(new g88(this, b2));
        this.Z = vc9Var;
        if (this.L != 1) {
            this.O.k(vc9Var);
        }
        yl2 yl2Var = new yl2(context, getResourceProvider(), b2);
        this.S = yl2Var;
        yl2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        r5b r5bVar = new r5b(context, this.S, 1, getResourceProvider());
        this.R = r5bVar;
        r5bVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        bwe.X(this.R.d, ave.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        r5b r5bVar2 = this.R;
        if (ur6Var != null) {
            r5bVar2.d.setText(rf6.M0(2131747716, null));
        } else {
            r5bVar2.d.setText(rf6.M0(2131747705, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, g2i.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new q87(this, (byte) 6));
        if (ur6Var == null) {
            v0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.g0, g2i.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            bwe.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(pm.M(48.0f));
            this.j0.addView(this.d0, g2i.e(-1, 48, 83));
            this.d0.setOnTouchListener(new n42((byte) 16));
            jw3 jw3Var = this.h0;
            if (jw3Var != null) {
                jw3Var.q();
            }
            this.h0 = new jw3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(gg7.w1(zhf.w0).J0())});
            this.h0.setHint(rf6.M0(2131754447, null));
            this.h0.v();
            xv3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, g2i.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new ez4(this, (byte) 18));
            ju5 ju5Var = new ju5((byte) 12, context, this);
            this.e0 = ju5Var;
            ju5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, g2i.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(ave.g0(pm.M(56.0f), ave.v0(null, ave.M5, false), ave.v0(null, ave.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            bwe.s(this.i0, ave.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new jk((byte) 8));
            this.e0.addView(this.i0, g2i.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new ln6(this, (byte) 20));
            this.i0.setOnLongClickListener(new lu(this, (byte) 10));
            float M = pm.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(pm.o());
            wb wbVar = new wb((byte) 28, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, g2i.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(ur6Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        rb9 rb9Var4 = this.O;
        rb9Var4.a2 = true;
        rb9Var4.b2 = false;
        u0(0);
        return this.fragmentView;
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.A0));
        arrayList.add(new dwe(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        t7 t7Var = this.T;
        arrayList.add(new dwe(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.z0));
        arrayList.add(new dwe(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, this.y0));
        arrayList.add(new dwe(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.R9));
        return arrayList;
    }

    public final int i0(int i, Object obj) {
        boolean z = obj instanceof ds6;
        Object valueOf = z ? Integer.valueOf(((ds6) obj).C) : obj instanceof hs6 ? ((hs6) obj).B : null;
        if (valueOf == null) {
            return -1;
        }
        HashMap hashMap = this.b;
        boolean containsKey = hashMap.containsKey(valueOf);
        ArrayList arrayList = this.c;
        if (!containsKey) {
            hashMap.put(valueOf, obj);
            arrayList.add(valueOf);
            return -1;
        }
        hashMap.remove(valueOf);
        int indexOf = arrayList.indexOf(valueOf);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        if (this.e) {
            t0();
        }
        if (i >= 0) {
            if (z) {
                ((ds6) obj).e();
            } else if (obj instanceof hs6) {
                ((hs6) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pm.B(ave.v0(null, ave.U6, false)) > 0.721f;
    }

    public final void j0() {
        this.n.clear();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        this.R.e(false, true);
        o0();
    }

    public final id8 k0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof id8) {
                id8 id8Var = (id8) childAt;
                int intValue = ((Integer) id8Var.getTag()).intValue();
                ur6 ur6Var = this.N;
                if (ur6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ur6Var.e.size())) {
                    if (intValue == i) {
                        return id8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void l0(TLObject tLObject, boolean z) {
        hid hidVar = (hid) tLObject;
        gg7.w1(this.currentAccount).o4(hidVar.users, false);
        gg7.w1(this.currentAccount).h4(hidVar.chats, false);
        wi7.c0(this.currentAccount).s1(hidVar.users, hidVar.chats, true, true);
        String str = this.K;
        this.K = null;
        p0(str, "", z, false);
    }

    public final void m0(View view, Object obj) {
        boolean z = i0(-1, obj) == -1;
        if (view instanceof qia) {
            ((qia) view).b(this.c.contains(Integer.valueOf(((ds6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        u0(z ? 1 : 2);
        this.w0.w();
    }

    public final void n0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        p0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.R.d.setText(rf6.M0(2131747705, null));
        } else {
            this.R.d.setText(rf6.a0("NoResultFoundFor", null, 2131747702, this.w));
        }
        v0();
    }

    public final void o0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(loa.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        jw3 jw3Var = this.h0;
        if (jw3Var == null || !jw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        jw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ws7.f(this.currentAccount).n(this, ws7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        jw3 jw3Var = this.h0;
        if (jw3Var != null) {
            jw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        rb9 rb9Var = this.O;
        if (rb9Var == null) {
            return;
        }
        if (!this.h0.e) {
            rb9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        jw3 jw3Var = this.h0;
        if (jw3Var != null) {
            jw3Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.H(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.Q(this.t0, false);
                this.t0 = null;
                n0(this.T.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (!z || (t7Var = this.T) == null) {
            return;
        }
        pm.J3(t7Var.getSearchField());
    }

    public final void p0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.K = str;
        this.r = true;
        gg7 w1 = gg7.w1(this.currentAccount);
        gg7 w12 = gg7.w1(this.currentAccount);
        TLObject g2 = w1.g2(z ? w12.u3 : w12.v3);
        if (!(g2 instanceof s8d)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            n5e n5eVar = new n5e();
            gg7 w13 = gg7.w1(this.currentAccount);
            n5eVar.username = z ? w13.u3 : w13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(n5eVar, new x91(this, z, (byte) 10));
            return;
        }
        s8d s8dVar = (s8d) g2;
        sae saeVar = new sae();
        saeVar.query = str == null ? "" : str;
        saeVar.bot = gg7.w1(this.currentAccount).u1(s8dVar);
        saeVar.offset = str2;
        wu1 wu1Var = this.Y;
        if (wu1Var != null) {
            long a = wu1Var.a();
            if (nth.B(a)) {
                saeVar.peer = new p4c();
            } else {
                saeVar.peer = getMessagesController().n1(a);
            }
        } else {
            saeVar.peer = new p4c();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(saeVar, new ee7(this, str, i, z, s8dVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void q0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        jw3 jw3Var = this.h0;
        if (jw3Var != null && jw3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof ds6) {
                ((ds6) obj).a = this.h0.getText().toString();
            } else if (obj instanceof hs6) {
                ((hs6) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.d0(i, false, z);
        if (this.X != 2) {
            ne8 ne8Var = this.w0;
            if (ne8Var == null || ne8Var.e()) {
                finishFragment();
            }
        }
    }

    public final void r0(int i, boolean z) {
        this.L = i;
        this.M = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.L = 1;
    }

    public final boolean s0(boolean z, boolean z2) {
        if (this.h0 != null) {
            if (z != (this.d0.getTag() != null)) {
                AnimatorSet animatorSet = this.o0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.d0.setTag(z ? 1 : null);
                if (this.h0.getEditText().isFocused()) {
                    pm.x1(this.h0.getEditText());
                }
                this.h0.m(true);
                if (z) {
                    this.d0.setVisibility(0);
                    this.e0.setVisibility(0);
                }
                if (!z2) {
                    this.e0.setScaleX(z ? 1.0f : 0.2f);
                    this.e0.setScaleY(z ? 1.0f : 0.2f);
                    this.e0.setAlpha(z ? 1.0f : 0.0f);
                    this.f0.setScaleX(z ? 1.0f : 0.2f);
                    this.f0.setScaleY(z ? 1.0f : 0.2f);
                    this.f0.setAlpha(z ? 1.0f : 0.0f);
                    this.d0.setTranslationY(z ? 0.0f : pm.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : pm.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ju5 ju5Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(ju5Var, (Property<ju5, Float>) property, z ? 1.0f : 0.2f));
                ju5 ju5Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(ju5Var2, (Property<ju5, Float>) property2, z ? 1.0f : 0.2f));
                ju5 ju5Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ju5Var3, (Property<ju5, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : pm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : pm.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new ij4(this, z, (byte) 20));
                this.o0.start();
                return true;
            }
        }
        return false;
    }

    public final void t0() {
        if (this.e) {
            int childCount = this.O.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.O.getChildAt(i);
                boolean z = childAt instanceof id8;
                ur6 ur6Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    id8 id8Var = (id8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (ur6Var != null) {
                        id8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((ds6) ur6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        id8Var.setNum(this.e ? arrayList.indexOf(((hs6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof qia) {
                    ((qia) childAt).b(arrayList.indexOf(Integer.valueOf(((ds6) ur6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void u0(int i) {
        int size = this.b.size();
        wb wbVar = this.f0;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            s0(false, i != 0);
            return;
        }
        wbVar.invalidate();
        if (s0(true, i != 0) || i == 0) {
            this.f0.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            return;
        }
        this.f0.setPivotX(pm.M(21.0f));
        this.f0.setPivotY(pm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void v0() {
        String str;
        st stVar = this.P;
        if (stVar != null) {
            stVar.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
