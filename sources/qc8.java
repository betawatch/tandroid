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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qc8 extends e implements hq7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final kq6 K;
    public ra9 L;
    public s20 M;
    public mc8 N;
    public u6b O;
    public bm2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final cv1 V;
    public yb9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public i46 b0;
    public final ArrayList c;
    public tb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public vu3 e0;
    public final ArrayList f;
    public ImageView f0;
    public lc8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public m8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public a8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public oc8 t0;
    public pc8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final kc8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public qc8(int i, kq6 kq6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, cv1 cv1Var, boolean z2) {
        super(null);
        this.f = new ArrayList();
        this.h = new HashMap();
        this.n = new ArrayList();
        this.s = true;
        this.J = true;
        this.S = 100;
        this.h0 = (byte) 3;
        this.i0 = new TextPaint(1);
        this.j0 = new RectF();
        this.k0 = new Paint(1);
        this.r0 = true;
        this.y0 = new kc8(this);
        this.K = kq6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = cv1Var;
        this.F = z;
        this.s0 = z2;
        if (kq6Var == null) {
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
            this.v0 = xrb.lh;
            this.w0 = xrb.Yg;
            this.x0 = xrb.Zg;
        } else {
            this.v0 = xrb.h5;
            this.w0 = xrb.j5;
            this.x0 = xrb.I5;
        }
    }

    public final int a0(int i, Object obj) {
        boolean z = obj instanceof uq6;
        Object valueOf = z ? Integer.valueOf(((uq6) obj).C) : obj instanceof yq6 ? ((yq6) obj).B : null;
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
            l0();
        }
        if (i >= 0) {
            if (z) {
                ((uq6) obj).e();
            } else if (obj instanceof yq6) {
                ((yq6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.da));
    }

    public final void b0() {
        this.n.clear();
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        this.O.e(false, true);
        g0();
    }

    public final ib8 c0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof ib8) {
                ib8 ib8Var = (ib8) childAt;
                int intValue = ((Integer) ib8Var.getTag()).intValue();
                kq6 kq6Var = this.K;
                if (kq6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= kq6Var.e.size())) {
                    if (intValue == i) {
                        return ib8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        vsb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        vsb.l(aVar2, 5, i2, null);
        vsb.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        vsb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        kq6 kq6Var = this.K;
        if (kq6Var != null) {
            this.actionBar.setTitle(kq6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(xd6.M0(2131745481, null));
        } else if (z) {
            this.actionBar.setTitle(xd6.M0(2131745484, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new co5(this, (byte) 21));
        if (this.m0) {
            r7 a = this.actionBar.t().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new bj4((Object) this, (byte) 25));
            this.R = a.e(1, R.drawable.msg_list, xd6.M0(2131745065, null));
            a.e(2, R.drawable.msg_openin, xd6.M0(2131747515, null));
        }
        if (kq6Var == null) {
            r7 a2 = this.actionBar.t().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new cm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            vsb.X(searchField, i2, null);
            vsb.v(searchField, i2, null);
            vsb.D(searchField, xrb.Me, null);
            if (!z) {
                this.Q.setSearchFieldHint(xd6.M0(2131745481, null));
            } else if (z) {
                this.Q.setSearchFieldHint(xd6.M0(2131745484, null));
            }
        }
        lc8 lc8Var = new lc8(this, context);
        this.g0 = lc8Var;
        vsb.h(i, null, lc8Var);
        this.fragmentView = this.g0;
        ra9 ra9Var = new ra9(context, null);
        this.L = ra9Var;
        ra9Var.setPadding(hl.M(2.0f), hl.M(2.0f), hl.M(2.0f), hl.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        ra9 ra9Var2 = this.L;
        mc8 mc8Var = new mc8(4);
        this.N = mc8Var;
        ra9Var2.setLayoutManager(mc8Var);
        byte b3 = 12;
        this.N.O = new cr1(this, b3);
        this.g0.addView(this.L, rwe.e(-1, -1, 51));
        ra9 ra9Var3 = this.L;
        s20 s20Var = new s20(this, context, b3);
        this.M = s20Var;
        ra9Var3.setAdapter(s20Var);
        vsb.H(this.L, i, null);
        this.L.setOnItemClickListener(new di4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new ic8(this, b2));
        }
        yb9 yb9Var = new yb9(new yj3((Object) this, (byte) 28));
        this.W = yb9Var;
        if (this.I != 1) {
            this.L.F.add(yb9Var);
        }
        bm2 bm2Var = new bm2(context, getResourceProvider(), b2);
        this.P = bm2Var;
        bm2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        u6b u6bVar = new u6b(context, this.P, 1, getResourceProvider());
        this.O = u6bVar;
        u6bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        vsb.X(this.O.d, xrb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        u6b u6bVar2 = this.O;
        if (kq6Var != null) {
            u6bVar2.d.setText(xd6.M0(2131747903, null));
        } else {
            u6bVar2.d.setText(xd6.M0(2131747892, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, rwe.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new jc8(this, b));
        if (kq6Var == null) {
            n0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(hl.M(48.0f));
            this.g0.addView(this.d0, rwe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            vsb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(hl.M(48.0f));
            this.g0.addView(this.a0, rwe.e(-1, 48, 83));
            this.a0.setOnTouchListener(new e02((byte) 20));
            vu3 vu3Var = this.e0;
            if (vu3Var != null) {
                vu3Var.o();
            }
            this.e0 = new vu3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ef7.s1(wec.t0).H0())});
            this.e0.setHint(xd6.M0(2131754447, null));
            this.e0.s();
            lu3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, rwe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new xj6(this, (byte) 6));
            byte b4 = 9;
            i46 i46Var = new i46(b4, context, this);
            this.b0 = i46Var;
            i46Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, rwe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(xrb.h0(hl.M(56.0f), xrb.w0(null, xrb.S5, false), xrb.w0(null, xrb.T5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            vsb.s(this.f0, xrb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new yi(b4));
            this.b0.addView(this.f0, rwe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new tt7(this, (byte) 13));
            this.f0.setOnLongClickListener(new ys(this, b4));
            float M = hl.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(hl.o());
            tb tbVar = new tb((byte) 26, context, this);
            this.c0 = tbVar;
            tbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, rwe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(kq6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        ra9 ra9Var4 = this.L;
        ra9Var4.X1 = true;
        ra9Var4.Y1 = false;
        m0(0);
        return this.fragmentView;
    }

    public final /* synthetic */ void d0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ef7.s1(this.currentAccount).j4(tL_contacts_resolvedPeer.users, false);
        ef7.s1(this.currentAccount).c4(tL_contacts_resolvedPeer.chats, false);
        uh7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        h0(str, "", z, false);
    }

    @Override // hq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.s) {
            removeSelfFromStack(true);
        }
    }

    public final void e0(View view, Object obj) {
        boolean z = a0(-1, obj) == -1;
        if (view instanceof sia) {
            ((sia) view).b(this.c.contains(Integer.valueOf(((uq6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        m0(z ? 1 : 2);
        this.t0.k();
    }

    public final void f0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        h0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(xd6.M0(2131747892, null));
        } else {
            this.O.d.setText(xd6.a0("NoResultFoundFor", null, 2131747889, this.w));
        }
        n0();
    }

    public final void g0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(jl9.j(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xsb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.v0));
        arrayList.add(new xsb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.v0));
        arrayList.add(new xsb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.w0));
        arrayList.add(new xsb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.w0));
        arrayList.add(new xsb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.x0));
        arrayList.add(new xsb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.w0));
        r7 r7Var = this.Q;
        arrayList.add(new xsb(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.w0));
        arrayList.add(new xsb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, this.v0));
        arrayList.add(new xsb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.X9));
        return arrayList;
    }

    public final void h0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.H = str;
        this.r = true;
        ef7 s1 = ef7.s1(this.currentAccount);
        ef7 s12 = ef7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.p3 : s12.q3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            ef7 s13 = ef7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.p3 : s13.q3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new s81((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = ef7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        cv1 cv1Var = this.V;
        if (cv1Var != null) {
            long a = cv1Var.a();
            if (ig3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new ad7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void i0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        vu3 vu3Var = this.e0;
        if (vu3Var != null && vu3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof uq6) {
                ((uq6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof yq6) {
                ((yq6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.s(i, false, z);
        if (this.U != 2) {
            oc8 oc8Var = this.t0;
            if (oc8Var == null || oc8Var.f()) {
                finishFragment();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return hl.B(xrb.w0(null, xrb.a7, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.I = 1;
    }

    public final boolean k0(boolean z, boolean z2) {
        if (this.e0 != null) {
            if (z != (this.a0.getTag() != null)) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.a0.setTag(z ? 1 : null);
                if (this.e0.getEditText().isFocused()) {
                    hl.u1(this.e0.getEditText());
                }
                this.e0.k(true);
                if (z) {
                    this.a0.setVisibility(0);
                    this.b0.setVisibility(0);
                }
                if (!z2) {
                    this.b0.setScaleX(z ? 1.0f : 0.2f);
                    this.b0.setScaleY(z ? 1.0f : 0.2f);
                    this.b0.setAlpha(z ? 1.0f : 0.0f);
                    this.c0.setScaleX(z ? 1.0f : 0.2f);
                    this.c0.setScaleY(z ? 1.0f : 0.2f);
                    this.c0.setAlpha(z ? 1.0f : 0.0f);
                    this.a0.setTranslationY(z ? 0.0f : hl.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : hl.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                i46 i46Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(i46Var, (Property<i46, Float>) property, z ? 1.0f : 0.2f));
                i46 i46Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(i46Var2, (Property<i46, Float>) property2, z ? 1.0f : 0.2f));
                i46 i46Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(i46Var3, (Property<i46, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : hl.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : hl.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new jg4((byte) 21, this, z));
                this.l0.start();
                return true;
            }
        }
        return false;
    }

    public final void l0() {
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z = childAt instanceof ib8;
                kq6 kq6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    ib8 ib8Var = (ib8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (kq6Var != null) {
                        ib8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((uq6) kq6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        ib8Var.setNum(this.e ? arrayList.indexOf(((yq6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof sia) {
                    ((sia) childAt).b(arrayList.indexOf(Integer.valueOf(((uq6) kq6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void m0(int i) {
        int size = this.b.size();
        tb tbVar = this.c0;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            k0(false, i != 0);
            return;
        }
        tbVar.invalidate();
        if (k0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(hl.M(21.0f));
        this.c0.setPivotY(hl.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void n0() {
        String str;
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        vu3 vu3Var = this.e0;
        if (vu3Var == null || !vu3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        vu3Var.k(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        lq7.f(this.currentAccount).b(this, lq7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        lq7.f(this.currentAccount).n(this, lq7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        vu3 vu3Var = this.e0;
        if (vu3Var != null) {
            vu3Var.o();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        ra9 ra9Var = this.L;
        if (ra9Var == null) {
            return;
        }
        if (!this.e0.e) {
            ra9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        s20 s20Var = this.M;
        if (s20Var != null) {
            s20Var.f();
        }
        vu3 vu3Var = this.e0;
        if (vu3Var != null) {
            vu3Var.s();
        }
        r7 r7Var = this.Q;
        if (r7Var != null) {
            r7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                f0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        r7 r7Var;
        if (!z || (r7Var = this.Q) == null) {
            return;
        }
        hl.F3(r7Var.getSearchField());
    }
}
