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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bp8 extends e implements m28 {
    public final int A0;
    public final uo8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final v07 N;
    public pn9 O;
    public la2 P;
    public xo8 Q;
    public ilb R;
    public zp2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final qx1 Y;
    public uo9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public ye6 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public a14 h0;
    public ImageView i0;
    public wo8 j0;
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
    public zo8 w0;
    public String x;
    public ap8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public bp8(int i, v07 v07Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, qx1 qx1Var, boolean z2) {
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
        this.B0 = new uo8(this);
        this.N = v07Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = qx1Var;
        this.I = z;
        this.v0 = z2;
        if (v07Var == null) {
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
            this.y0 = fqd.dh;
            this.z0 = fqd.Qg;
            this.A0 = fqd.Rg;
        } else {
            this.y0 = fqd.b5;
            this.z0 = fqd.d5;
            this.A0 = fqd.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        hrd.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        hrd.l(aVar2, 5, i2, null);
        hrd.l(this.actionBar, 1, i2, null);
        hrd.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        v07 v07Var = this.N;
        if (v07Var != null) {
            this.actionBar.setTitle(v07Var.c);
        } else if (!z) {
            this.actionBar.setTitle(oo6.M0(2131745323, null));
        } else if (z) {
            this.actionBar.setTitle(oo6.M0(2131745326, null));
        }
        byte b = 20;
        this.actionBar.setActionBarMenuOnItemClick(new r46(this, b));
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new al3((Object) this, (byte) 28));
            this.U = a.e(1, R.drawable.msg_list, oo6.M0(2131744901, null));
            a.e(2, R.drawable.msg_openin, oo6.M0(2131747361, null));
        }
        if (v07Var == null) {
            t7 a2 = this.actionBar.y().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.L = new yo0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            hrd.X(searchField, i2, null);
            hrd.v(searchField, i2, null);
            hrd.D(searchField, fqd.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(oo6.M0(2131745323, null));
            } else if (z) {
                this.T.setSearchFieldHint(oo6.M0(2131745326, null));
            }
        }
        wo8 wo8Var = new wo8(this, context);
        this.j0 = wo8Var;
        hrd.h(i, null, wo8Var);
        this.fragmentView = this.j0;
        pn9 pn9Var = new pn9(context, null);
        this.O = pn9Var;
        pn9Var.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        pn9 pn9Var2 = this.O;
        byte b2 = 4;
        xo8 xo8Var = new xo8(4);
        this.Q = xo8Var;
        pn9Var2.setLayoutManager(xo8Var);
        this.Q.O = new rt0(this, (byte) 13);
        this.j0.addView(this.O, hyg.e(-1, -1, 51));
        pn9 pn9Var3 = this.O;
        la2 la2Var = new la2(this, context, (byte) 11);
        this.P = la2Var;
        pn9Var3.setAdapter(la2Var);
        hrd.H(this.O, i, null);
        this.O.setOnItemClickListener(new to4(this, b));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new to8(this, (byte) 3));
        }
        uo9 uo9Var = new uo9(new yo4((Object) this, (byte) 27));
        this.Z = uo9Var;
        if (this.L != 1) {
            this.O.k(uo9Var);
        }
        zp2 zp2Var = new zp2(context, getResourceProvider(), (byte) 3);
        this.S = zp2Var;
        zp2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        ilb ilbVar = new ilb(context, this.S, 1, getResourceProvider());
        this.R = ilbVar;
        ilbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        hrd.X(this.R.d, fqd.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        ilb ilbVar2 = this.R;
        if (v07Var != null) {
            ilbVar2.d.setText(oo6.M0(2131747749, null));
        } else {
            ilbVar2.d.setText(oo6.M0(2131747738, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, hyg.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new nj7(this, b2));
        if (v07Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(an.M(48.0f));
            this.j0.addView(this.g0, hyg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            hrd.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(an.M(48.0f));
            this.j0.addView(this.d0, hyg.e(-1, 48, 83));
            this.d0.setOnTouchListener(new p72((byte) 16));
            a14 a14Var = this.h0;
            if (a14Var != null) {
                a14Var.q();
            }
            this.h0 = new a14(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(wp7.w1(aee.w0).J0())});
            this.h0.setHint(oo6.M0(2131754447, null));
            this.h0.v();
            n04 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, hyg.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            byte b3 = 9;
            this.h0.getEditText().addTextChangedListener(new gs6(this, b3));
            ye6 ye6Var = new ye6(b3, context, this);
            this.e0 = ye6Var;
            ye6Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, hyg.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(fqd.g0(an.M(56.0f), fqd.v0(null, fqd.M5, false), fqd.v0(null, fqd.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            hrd.s(this.i0, fqd.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new sk((byte) 7));
            this.e0.addView(this.i0, hyg.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new nw6(this, (byte) 20));
            this.i0.setOnLongClickListener(new yu(this, (byte) 10));
            float M = an.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(an.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, hyg.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(v07Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        pn9 pn9Var4 = this.O;
        pn9Var4.a2 = true;
        pn9Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == q28.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jrd(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.y0));
        arrayList.add(new jrd(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.y0));
        arrayList.add(new jrd(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.z0));
        arrayList.add(new jrd(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.z0));
        arrayList.add(new jrd(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.A0));
        arrayList.add(new jrd(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.z0));
        t7 t7Var = this.T;
        arrayList.add(new jrd(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.z0));
        arrayList.add(new jrd(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (ird) null, this.y0));
        arrayList.add(new jrd(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (ird) null, fqd.R9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return an.B(fqd.v0(null, fqd.U6, false)) > 0.721f;
    }

    public final int j0(int i, Object obj) {
        boolean z = obj instanceof f17;
        Object valueOf = z ? Integer.valueOf(((f17) obj).C) : obj instanceof j17 ? ((j17) obj).B : null;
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
            u0();
        }
        if (i >= 0) {
            if (z) {
                ((f17) obj).e();
            } else if (obj instanceof j17) {
                ((j17) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    public final void k0() {
        this.n.clear();
        la2 la2Var = this.P;
        if (la2Var != null) {
            la2Var.f();
        }
        this.R.e(false, true);
        p0();
    }

    public final un8 l0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof un8) {
                un8 un8Var = (un8) childAt;
                int intValue = ((Integer) un8Var.getTag()).intValue();
                v07 v07Var = this.N;
                if (v07Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= v07Var.e.size())) {
                    if (intValue == i) {
                        return un8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void m0(TLObject tLObject, boolean z) {
        aic aicVar = (aic) tLObject;
        wp7.w1(this.currentAccount).q4(aicVar.users, false);
        wp7.w1(this.currentAccount).j4(aicVar.chats, false);
        ms7.b0(this.currentAccount).r1(aicVar.users, aicVar.chats, true, true);
        String str = this.K;
        this.K = null;
        q0(str, "", z, false);
    }

    public final void n0(View view, Object obj) {
        boolean z = j0(-1, obj) == -1;
        if (view instanceof rwa) {
            ((rwa) view).b(this.c.contains(Integer.valueOf(((f17) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        v0(z ? 1 : 2);
        this.w0.u();
    }

    public final void o0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        q0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.R.d.setText(oo6.M0(2131747738, null));
        } else {
            this.R.d.setText(oo6.a0("NoResultFoundFor", null, 2131747735, this.w));
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        a14 a14Var = this.h0;
        if (a14Var == null || !a14Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        a14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        q28.f(this.currentAccount).b(this, q28.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        q28.f(this.currentAccount).n(this, q28.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        a14 a14Var = this.h0;
        if (a14Var != null) {
            a14Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        pn9 pn9Var = this.O;
        if (pn9Var == null) {
            return;
        }
        if (!this.h0.e) {
            pn9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        la2 la2Var = this.P;
        if (la2Var != null) {
            la2Var.f();
        }
        a14 a14Var = this.h0;
        if (a14Var != null) {
            a14Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.P(this.t0, false);
                this.t0 = null;
                o0(this.T.getSearchField());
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
        an.J3(t7Var.getSearchField());
    }

    public final void p0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(uwb.i(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void q0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.K = str;
        this.r = true;
        wp7 w1 = wp7.w1(this.currentAccount);
        wp7 w12 = wp7.w1(this.currentAccount);
        TLObject g2 = w1.g2(z ? w12.u3 : w12.v3);
        if (!(g2 instanceof TLRPC.User)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            f0d f0dVar = new f0d();
            wp7 w13 = wp7.w1(this.currentAccount);
            f0dVar.username = z ? w13.u3 : w13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(f0dVar, new ob1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) g2;
        n5d n5dVar = new n5d();
        n5dVar.query = str == null ? "" : str;
        n5dVar.bot = wp7.w1(this.currentAccount).u1(user);
        n5dVar.offset = str2;
        qx1 qx1Var = this.Y;
        if (qx1Var != null) {
            long a = qx1Var.a();
            if (cm3.B(a)) {
                n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                n5dVar.peer = getMessagesController().n1(a);
            }
        } else {
            n5dVar.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(n5dVar, new qn7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        a14 a14Var = this.h0;
        if (a14Var != null && a14Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof f17) {
                ((f17) obj).a = this.h0.getText().toString();
            } else if (obj instanceof j17) {
                ((j17) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.U(i, false, z);
        if (this.X != 2) {
            zo8 zo8Var = this.w0;
            if (zo8Var == null || zo8Var.g()) {
                finishFragment();
            }
        }
    }

    public final void s0(int i, boolean z) {
        this.L = i;
        this.M = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.L = 1;
    }

    public final boolean t0(boolean z, boolean z2) {
        if (this.h0 != null) {
            if (z != (this.d0.getTag() != null)) {
                AnimatorSet animatorSet = this.o0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.d0.setTag(z ? 1 : null);
                if (this.h0.getEditText().isFocused()) {
                    an.x1(this.h0.getEditText());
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
                    this.d0.setTranslationY(z ? 0.0f : an.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : an.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                ye6 ye6Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(ye6Var, (Property<ye6, Float>) property, z ? 1.0f : 0.2f));
                ye6 ye6Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(ye6Var2, (Property<ye6, Float>) property2, z ? 1.0f : 0.2f));
                ye6 ye6Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(ye6Var3, (Property<ye6, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : an.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : an.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new op4((byte) 20, this, z));
                this.o0.start();
                return true;
            }
        }
        return false;
    }

    public final void u0() {
        if (this.e) {
            int childCount = this.O.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.O.getChildAt(i);
                boolean z = childAt instanceof un8;
                v07 v07Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    un8 un8Var = (un8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (v07Var != null) {
                        un8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((f17) v07Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        un8Var.setNum(this.e ? arrayList.indexOf(((j17) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof rwa) {
                    ((rwa) childAt).b(arrayList.indexOf(Integer.valueOf(((f17) v07Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void v0(int i) {
        int size = this.b.size();
        wb wbVar = this.f0;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            t0(false, i != 0);
            return;
        }
        wbVar.invalidate();
        if (t0(true, i != 0) || i == 0) {
            this.f0.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            return;
        }
        this.f0.setPivotX(an.M(21.0f));
        this.f0.setPivotY(an.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void w0() {
        String str;
        la2 la2Var = this.P;
        if (la2Var != null) {
            la2Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
