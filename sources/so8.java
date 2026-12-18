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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class so8 extends e implements r18 {
    public final int A0;
    public final mo8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final f07 N;
    public bn9 O;
    public w92 P;
    public oo8 Q;
    public rkb R;
    public gp2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final zw1 Y;
    public go9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public la6 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public yz3 h0;
    public ImageView i0;
    public no8 j0;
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
    public qo8 w0;
    public String x;
    public ro8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public so8(int i, f07 f07Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, zw1 zw1Var, boolean z2) {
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
        this.B0 = new mo8(this);
        this.N = f07Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = zw1Var;
        this.I = z;
        this.v0 = z2;
        if (f07Var == null) {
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
            this.y0 = j6c.dh;
            this.z0 = j6c.Qg;
            this.A0 = j6c.Rg;
        } else {
            this.y0 = j6c.b5;
            this.z0 = j6c.d5;
            this.A0 = j6c.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        m7c.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        m7c.l(aVar2, 5, i2, null);
        m7c.l(this.actionBar, 1, i2, null);
        byte b = 3;
        m7c.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        f07 f07Var = this.N;
        if (f07Var != null) {
            this.actionBar.setTitle(f07Var.c);
        } else if (!z) {
            this.actionBar.setTitle(on6.M0(2131745365, null));
        } else if (z) {
            this.actionBar.setTitle(on6.M0(2131745368, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new t36(this, (byte) 21));
        byte b2 = 2;
        if (this.p0) {
            t7 a = this.actionBar.w().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new kf8(this, b2));
            this.U = a.e(1, R.drawable.msg_list, on6.M0(2131744943, null));
            a.e(2, R.drawable.msg_openin, on6.M0(2131747402, null));
        }
        if (f07Var == null) {
            t7 a2 = this.actionBar.w().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.L = new co0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            m7c.X(searchField, i2, null);
            m7c.v(searchField, i2, null);
            m7c.D(searchField, j6c.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(on6.M0(2131745365, null));
            } else if (z) {
                this.T.setSearchFieldHint(on6.M0(2131745368, null));
            }
        }
        no8 no8Var = new no8(this, context);
        this.j0 = no8Var;
        m7c.h(i, null, no8Var);
        this.fragmentView = this.j0;
        bn9 bn9Var = new bn9(context, null);
        this.O = bn9Var;
        bn9Var.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        bn9 bn9Var2 = this.O;
        oo8 oo8Var = new oo8(4);
        this.Q = oo8Var;
        bn9Var2.setLayoutManager(oo8Var);
        this.Q.O = new ws0(this, (byte) 13);
        this.j0.addView(this.O, zdf.e(-1, -1, 51));
        bn9 bn9Var3 = this.O;
        w92 w92Var = new w92(this, context, (byte) 11);
        this.P = w92Var;
        bn9Var3.setAdapter(w92Var);
        m7c.H(this.O, i, null);
        this.O.setOnItemClickListener(new qo4(this, (byte) 19));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new lo8(this, b));
        }
        go9 go9Var = new go9(new br4((Object) this, (byte) 26));
        this.Z = go9Var;
        if (this.L != 1) {
            this.O.k(go9Var);
        }
        gp2 gp2Var = new gp2(context, getResourceProvider(), b);
        this.S = gp2Var;
        gp2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        rkb rkbVar = new rkb(context, this.S, 1, getResourceProvider());
        this.R = rkbVar;
        rkbVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        m7c.X(this.R.d, j6c.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        rkb rkbVar2 = this.R;
        if (f07Var != null) {
            rkbVar2.d.setText(on6.M0(2131747790, null));
        } else {
            rkbVar2.d.setText(on6.M0(2131747779, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, zdf.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new xu7(this, b));
        if (f07Var == null) {
            v0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(cm.M(48.0f));
            this.j0.addView(this.g0, zdf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            m7c.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(cm.M(48.0f));
            this.j0.addView(this.d0, zdf.e(-1, 48, 83));
            this.d0.setOnTouchListener(new a72((byte) 16));
            yz3 yz3Var = this.h0;
            if (yz3Var != null) {
                yz3Var.q();
            }
            byte b3 = 8;
            this.h0 = new yz3(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(ep7.s1(ztc.w0).H0())});
            this.h0.setHint(on6.M0(2131754447, null));
            this.h0.v();
            lz3 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            this.h0.getEditText().addTextChangedListener(new xr6(this, b3));
            byte b4 = 10;
            la6 la6Var = new la6(b4, context, this);
            this.e0 = la6Var;
            la6Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, zdf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(j6c.f0(cm.M(56.0f), j6c.v0(null, j6c.M5, false), j6c.v0(null, j6c.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            m7c.s(this.i0, j6c.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new tj((byte) 7));
            this.e0.addView(this.i0, zdf.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new k67(this, (byte) 18));
            this.i0.setOnLongClickListener(new au(this, b4));
            float M = cm.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(cm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, zdf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(f07Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        bn9 bn9Var4 = this.O;
        bn9Var4.a2 = true;
        bn9Var4.b2 = false;
        u0(0);
        return this.fragmentView;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new o7c(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.A0));
        arrayList.add(new o7c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        t7 t7Var = this.T;
        arrayList.add(new o7c(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.z0));
        arrayList.add(new o7c(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, this.y0));
        arrayList.add(new o7c(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.R9));
        return arrayList;
    }

    public final int i0(int i, Object obj) {
        boolean z = obj instanceof p07;
        Object valueOf = z ? Integer.valueOf(((p07) obj).C) : obj instanceof t07 ? ((t07) obj).B : null;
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
                ((p07) obj).e();
            } else if (obj instanceof t07) {
                ((t07) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return cm.B(j6c.v0(null, j6c.U6, false)) > 0.721f;
    }

    public final void j0() {
        this.n.clear();
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        this.R.e(false, true);
        o0();
    }

    public final mn8 k0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof mn8) {
                mn8 mn8Var = (mn8) childAt;
                int intValue = ((Integer) mn8Var.getTag()).intValue();
                f07 f07Var = this.N;
                if (f07Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= f07Var.e.size())) {
                    if (intValue == i) {
                        return mn8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void l0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        ep7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        ep7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        sr7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.K;
        this.K = null;
        p0(str, "", z, false);
    }

    public final void m0(View view, Object obj) {
        boolean z = i0(-1, obj) == -1;
        if (view instanceof jwa) {
            ((jwa) view).b(this.c.contains(Integer.valueOf(((p07) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        u0(z ? 1 : 2);
        this.w0.q();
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
            this.R.d.setText(on6.M0(2131747779, null));
        } else {
            this.R.d.setText(on6.a0("NoResultFoundFor", null, 2131747776, this.w));
        }
        v0();
    }

    public final void o0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(le9.l(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        yz3 yz3Var = this.h0;
        if (yz3Var == null || !yz3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        yz3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        v18.f(this.currentAccount).n(this, v18.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        yz3 yz3Var = this.h0;
        if (yz3Var != null) {
            yz3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        bn9 bn9Var = this.O;
        if (bn9Var == null) {
            return;
        }
        if (!this.h0.e) {
            bn9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        yz3 yz3Var = this.h0;
        if (yz3Var != null) {
            yz3Var.v();
        }
        t7 t7Var = this.T;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.t0)) {
                this.T.P(this.t0, false);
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
        cm.H3(t7Var.getSearchField());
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
        ep7 s1 = ep7.s1(this.currentAccount);
        ep7 s12 = ep7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.u3 : s12.v3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            ep7 s13 = ep7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.u3 : s13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new wa1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = ep7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        zw1 zw1Var = this.Y;
        if (zw1Var != null) {
            long a = zw1Var.a();
            if (gl3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new sm7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void q0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        yz3 yz3Var = this.h0;
        if (yz3Var != null && yz3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof p07) {
                ((p07) obj).a = this.h0.getText().toString();
            } else if (obj instanceof t07) {
                ((t07) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.N(i, false, z);
        if (this.X != 2) {
            qo8 qo8Var = this.w0;
            if (qo8Var == null || qo8Var.f()) {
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
                    cm.w1(this.h0.getEditText());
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
                    this.d0.setTranslationY(z ? 0.0f : cm.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : cm.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                la6 la6Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(la6Var, (Property<la6, Float>) property, z ? 1.0f : 0.2f));
                la6 la6Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(la6Var2, (Property<la6, Float>) property2, z ? 1.0f : 0.2f));
                la6 la6Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(la6Var3, (Property<la6, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : cm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : cm.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new ro4((byte) 20, this, z));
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
                boolean z = childAt instanceof mn8;
                f07 f07Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    mn8 mn8Var = (mn8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (f07Var != null) {
                        mn8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((p07) f07Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        mn8Var.setNum(this.e ? arrayList.indexOf(((t07) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof jwa) {
                    ((jwa) childAt).b(arrayList.indexOf(Integer.valueOf(((p07) f07Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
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
        this.f0.setPivotX(cm.M(21.0f));
        this.f0.setPivotY(cm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void v0() {
        String str;
        w92 w92Var = this.P;
        if (w92Var != null) {
            w92Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
