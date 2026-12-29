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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kj8 extends e implements ax7 {
    public final int A0;
    public final ej8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final rv6 N;
    public ch9 O;
    public n82 P;
    public gj8 Q;
    public scb R;
    public mn2 S;
    public r7 T;
    public a8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final yv1 Y;
    public gi9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public tx5 e0;
    public final ArrayList f;
    public ub f0;
    public View g0;
    public final HashMap h;
    public ay3 h0;
    public ImageView i0;
    public fj8 j0;
    public byte k0;
    public final TextPaint l0;
    public final RectF m0;
    public final ArrayList n;
    public final Paint n0;
    public AnimatorSet o0;
    public boolean p0;
    public m8 q0;
    public boolean r;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout r0;
    public boolean s;
    public a8[] s0;
    public String t0;
    public boolean u0;
    public final boolean v0;
    public String w;
    public ij8 w0;
    public String x;
    public jj8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public kj8(int i, rv6 rv6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, yv1 yv1Var, boolean z2) {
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
        this.B0 = new ej8(this);
        this.N = rv6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = yv1Var;
        this.I = z;
        this.v0 = z2;
        if (rv6Var == null) {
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
            this.y0 = yle.dh;
            this.z0 = yle.Qg;
            this.A0 = yle.Rg;
        } else {
            this.y0 = yle.b5;
            this.z0 = yle.d5;
            this.A0 = yle.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        ane.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        ane.l(aVar2, 5, i2, null);
        ane.l(this.actionBar, 1, i2, null);
        byte b = 3;
        ane.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        rv6 rv6Var = this.N;
        if (rv6Var != null) {
            this.actionBar.setTitle(rv6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(fj6.M0(2131745290, null));
        } else if (z) {
            this.actionBar.setTitle(fj6.M0(2131745293, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new gz5(this, (byte) 23));
        if (this.p0) {
            r7 a = this.actionBar.y().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new xa8(this, b));
            this.U = a.e(1, R.drawable.msg_list, fj6.M0(2131744868, null));
            a.e(2, R.drawable.msg_openin, fj6.M0(2131747328, null));
        }
        if (rv6Var == null) {
            r7 a2 = this.actionBar.y().a(0, R.drawable.outline_header_search);
            a2.O();
            a2.L = new co0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            ane.X(searchField, i2, null);
            ane.v(searchField, i2, null);
            ane.D(searchField, yle.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(fj6.M0(2131745290, null));
            } else if (z) {
                this.T.setSearchFieldHint(fj6.M0(2131745293, null));
            }
        }
        fj8 fj8Var = new fj8(this, context);
        this.j0 = fj8Var;
        ane.h(i, null, fj8Var);
        this.fragmentView = this.j0;
        ch9 ch9Var = new ch9(context, null);
        this.O = ch9Var;
        ch9Var.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        ch9 ch9Var2 = this.O;
        gj8 gj8Var = new gj8(4);
        this.Q = gj8Var;
        ch9Var2.setLayoutManager(gj8Var);
        byte b2 = 14;
        this.Q.O = new ts0(this, b2);
        this.j0.addView(this.O, euh.e(-1, -1, 51));
        ch9 ch9Var3 = this.O;
        n82 n82Var = new n82(this, context, (byte) 16);
        this.P = n82Var;
        ch9Var3.setAdapter(n82Var);
        ane.H(this.O, i, null);
        this.O.setOnItemClickListener(new el4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new dj8(this, b));
        }
        gi9 gi9Var = new gi9(new nk4(this));
        this.Z = gi9Var;
        if (this.L != 1) {
            this.O.k(gi9Var);
        }
        mn2 mn2Var = new mn2(context, getResourceProvider(), b);
        this.S = mn2Var;
        mn2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        scb scbVar = new scb(context, this.S, 1, getResourceProvider());
        this.R = scbVar;
        scbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        ane.X(this.R.d, yle.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        scb scbVar2 = this.R;
        if (rv6Var != null) {
            scbVar2.d.setText(fj6.M0(2131747716, null));
        } else {
            scbVar2.d.setText(fj6.M0(2131747705, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, euh.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new xd7(this, (byte) 5));
        if (rv6Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.g0, euh.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            ane.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(nm.M(48.0f));
            this.j0.addView(this.d0, euh.e(-1, 48, 83));
            this.d0.setOnTouchListener(new r52((byte) 16));
            ay3 ay3Var = this.h0;
            if (ay3Var != null) {
                ay3Var.q();
            }
            this.h0 = new ay3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(mk7.w1(t9f.w0).J0())});
            this.h0.setHint(fj6.M0(2131754447, null));
            this.h0.v();
            ox3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, euh.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new i25(this, b2));
            tx5 tx5Var = new tx5((byte) 12, context, this);
            this.e0 = tx5Var;
            tx5Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, euh.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(yle.g0(nm.M(56.0f), yle.v0(null, yle.M5, false), yle.v0(null, yle.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            ane.s(this.i0, yle.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new hk((byte) 8));
            this.e0.addView(this.i0, euh.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new cr6(this, (byte) 20));
            this.i0.setOnLongClickListener(new ku(this, (byte) 10));
            float M = nm.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(nm.o());
            ub ubVar = new ub((byte) 27, context, this);
            this.f0 = ubVar;
            ubVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, euh.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(rv6Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        ch9 ch9Var4 = this.O;
        ch9Var4.a2 = true;
        ch9Var4.b2 = false;
        v0(0);
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.A0));
        arrayList.add(new cne(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        r7 r7Var = this.T;
        arrayList.add(new cne(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.z0));
        arrayList.add(new cne(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, this.y0));
        arrayList.add(new cne(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.R9));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return nm.B(yle.v0(null, yle.U6, false)) > 0.721f;
    }

    public final int j0(int i, Object obj) {
        boolean z = obj instanceof bw6;
        Object valueOf = z ? Integer.valueOf(((bw6) obj).C) : obj instanceof fw6 ? ((fw6) obj).B : null;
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
                ((bw6) obj).e();
            } else if (obj instanceof fw6) {
                ((fw6) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    public final void k0() {
        this.n.clear();
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        this.R.e(false, true);
        p0();
    }

    public final ei8 l0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof ei8) {
                ei8 ei8Var = (ei8) childAt;
                int intValue = ((Integer) ei8Var.getTag()).intValue();
                rv6 rv6Var = this.N;
                if (rv6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= rv6Var.e.size())) {
                    if (intValue == i) {
                        return ei8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void m0(TLObject tLObject, boolean z) {
        fad fadVar = (fad) tLObject;
        mk7.w1(this.currentAccount).o4(fadVar.users, false);
        mk7.w1(this.currentAccount).h4(fadVar.chats, false);
        cn7.c0(this.currentAccount).s1(fadVar.users, fadVar.chats, true, true);
        String str = this.K;
        this.K = null;
        q0(str, "", z, false);
    }

    public final void n0(View view, Object obj) {
        boolean z = j0(-1, obj) == -1;
        if (view instanceof cpa) {
            ((cpa) view).b(this.c.contains(Integer.valueOf(((bw6) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        v0(z ? 1 : 2);
        this.w0.g();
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
            this.R.d.setText(fj6.M0(2131747705, null));
        } else {
            this.R.d.setText(fj6.a0("NoResultFoundFor", null, 2131747702, this.w));
        }
        w0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        ay3 ay3Var = this.h0;
        if (ay3Var == null || !ay3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        ay3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ex7.f(this.currentAccount).n(this, ex7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        ay3 ay3Var = this.h0;
        if (ay3Var != null) {
            ay3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        ch9 ch9Var = this.O;
        if (ch9Var == null) {
            return;
        }
        if (!this.h0.e) {
            ch9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        ay3 ay3Var = this.h0;
        if (ay3Var != null) {
            ay3Var.v();
        }
        r7 r7Var = this.T;
        if (r7Var != null) {
            r7Var.H(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.Q(this.t0, false);
                this.t0 = null;
                o0(this.T.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        r7 r7Var;
        if (!z || (r7Var = this.T) == null) {
            return;
        }
        nm.J3(r7Var.getSearchField());
    }

    public final void p0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(mob.j(i, "recent"), (String) this.n.get(i));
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
        mk7 w1 = mk7.w1(this.currentAccount);
        mk7 w12 = mk7.w1(this.currentAccount);
        TLObject g2 = w1.g2(z ? w12.u3 : w12.v3);
        if (!(g2 instanceof k2d)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            lwd lwdVar = new lwd();
            mk7 w13 = mk7.w1(this.currentAccount);
            lwdVar.username = z ? w13.u3 : w13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(lwdVar, new la1(this, z, (byte) 10));
            return;
        }
        k2d k2dVar = (k2d) g2;
        r1e r1eVar = new r1e();
        r1eVar.query = str == null ? "" : str;
        r1eVar.bot = mk7.w1(this.currentAccount).u1(k2dVar);
        r1eVar.offset = str2;
        yv1 yv1Var = this.Y;
        if (yv1Var != null) {
            long a = yv1Var.a();
            if (gj3.B(a)) {
                r1eVar.peer = new o8c();
            } else {
                r1eVar.peer = getMessagesController().n1(a);
            }
        } else {
            r1eVar.peer = new o8c();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(r1eVar, new ni7(this, str, i, z, k2dVar));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void r0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        ay3 ay3Var = this.h0;
        if (ay3Var != null && ay3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof bw6) {
                ((bw6) obj).a = this.h0.getText().toString();
            } else if (obj instanceof fw6) {
                ((fw6) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.n(i, false, z);
        if (this.X != 2) {
            ij8 ij8Var = this.w0;
            if (ij8Var == null || ij8Var.d()) {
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
                    nm.x1(this.h0.getEditText());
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
                    this.d0.setTranslationY(z ? 0.0f : nm.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : nm.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                tx5 tx5Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(tx5Var, (Property<tx5, Float>) property, z ? 1.0f : 0.2f));
                tx5 tx5Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(tx5Var2, (Property<tx5, Float>) property2, z ? 1.0f : 0.2f));
                tx5 tx5Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(tx5Var3, (Property<tx5, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<ub, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<ub, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<ub, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : nm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : nm.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new wl4(this, z, (byte) 20));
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
                boolean z = childAt instanceof ei8;
                rv6 rv6Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    ei8 ei8Var = (ei8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (rv6Var != null) {
                        ei8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((bw6) rv6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        ei8Var.setNum(this.e ? arrayList.indexOf(((fw6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof cpa) {
                    ((cpa) childAt).b(arrayList.indexOf(Integer.valueOf(((bw6) rv6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void v0(int i) {
        int size = this.b.size();
        ub ubVar = this.f0;
        if (size == 0) {
            ubVar.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            t0(false, i != 0);
            return;
        }
        ubVar.invalidate();
        if (t0(true, i != 0) || i == 0) {
            this.f0.setPivotX(0.0f);
            this.f0.setPivotY(0.0f);
            return;
        }
        this.f0.setPivotX(nm.M(21.0f));
        this.f0.setPivotY(nm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<ub, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<ub, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void w0() {
        String str;
        n82 n82Var = this.P;
        if (n82Var != null) {
            n82Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
