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
import org.telegram.tlgen.TLMethod_contacts_resolveUsername;
import org.telegram.tlgen.TLMethod_messages_getInlineBotResults;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class gq8 extends e implements f38 {
    public final int A0;
    public final yp8 B0;
    public int H;
    public final boolean I;
    public boolean J;
    public String K;
    public int L;
    public boolean M;
    public final q17 N;
    public uo9 O;
    public ta2 P;
    public cq8 Q;
    public omb R;
    public iq2 S;
    public t7 T;
    public c8 U;
    public int V;
    public boolean W;
    public final byte X;
    public final yx1 Y;
    public zp9 Z;
    public final boolean a;
    public byte a0;
    public final HashMap b;
    public boolean b0;
    public final ArrayList c;
    public boolean c0;
    public Editable d;
    public FrameLayout d0;
    public boolean e;
    public if6 e0;
    public final ArrayList f;
    public wb f0;
    public View g0;
    public final HashMap h;
    public g14 h0;
    public ImageView i0;
    public bq8 j0;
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
    public eq8 w0;
    public String x;
    public fq8 x0;
    public int y;
    public final int y0;
    public final int z0;

    /* JADX WARN: Multi-variable type inference failed */
    public gq8(int i, q17 q17Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, yx1 yx1Var, boolean z2) {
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
        this.B0 = new yp8(this);
        this.N = q17Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.X = i2;
        this.Y = yx1Var;
        this.I = z;
        this.v0 = z2;
        if (q17Var == null) {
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
            this.y0 = l8c.dh;
            this.z0 = l8c.Qg;
            this.A0 = l8c.Rg;
        } else {
            this.y0 = l8c.b5;
            this.z0 = l8c.d5;
            this.A0 = l8c.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.X9));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 0;
        this.c0 = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.y0;
        n9c.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.z0;
        n9c.l(aVar2, 5, i2, null);
        n9c.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        n9c.l(this.actionBar, 3, this.A0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        q17 q17Var = this.N;
        if (q17Var != null) {
            this.actionBar.setTitle(q17Var.c);
        } else if (!z) {
            this.actionBar.setTitle(xo6.M0(2131745320, null));
        } else if (z) {
            this.actionBar.setTitle(xo6.M0(2131745323, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new b56(this, (byte) 21));
        if (this.p0) {
            t7 a = this.actionBar.y().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new zp8(this, b));
            this.U = a.e(1, R.drawable.msg_list, xo6.M0(2131744898, null));
            a.e(2, R.drawable.msg_openin, xo6.M0(2131747358, null));
        }
        if (q17Var == null) {
            t7 a2 = this.actionBar.y().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.L = new cp0(this);
            this.T = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            n9c.X(searchField, i2, null);
            n9c.v(searchField, i2, null);
            n9c.D(searchField, l8c.Ge, null);
            if (!z) {
                this.T.setSearchFieldHint(xo6.M0(2131745320, null));
            } else if (z) {
                this.T.setSearchFieldHint(xo6.M0(2131745323, null));
            }
        }
        bq8 bq8Var = new bq8(this, context);
        this.j0 = bq8Var;
        n9c.h(i, null, bq8Var);
        this.fragmentView = this.j0;
        uo9 uo9Var = new uo9(context, null);
        this.O = uo9Var;
        uo9Var.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(50.0f));
        this.O.setClipToPadding(false);
        this.O.setHorizontalScrollBarEnabled(false);
        this.O.setVerticalScrollBarEnabled(false);
        this.O.setItemAnimator(null);
        this.O.setLayoutAnimation(null);
        uo9 uo9Var2 = this.O;
        byte b3 = 4;
        cq8 cq8Var = new cq8(4);
        this.Q = cq8Var;
        uo9Var2.setLayoutManager(cq8Var);
        this.Q.O = new wt0(this, (byte) 13);
        this.j0.addView(this.O, mgf.e(-1, -1, 51));
        uo9 uo9Var3 = this.O;
        ta2 ta2Var = new ta2(this, context, (byte) 11);
        this.P = ta2Var;
        uo9Var3.setAdapter(ta2Var);
        n9c.H(this.O, i, null);
        this.O.setOnItemClickListener(new ep4(this, (byte) 20));
        if (this.L != 1) {
            this.O.setOnItemLongClickListener(new xp8(this, b2));
        }
        zp9 zp9Var = new zp9(new up4((Object) this, (byte) 29));
        this.Z = zp9Var;
        if (this.L != 1) {
            this.O.k(zp9Var);
        }
        iq2 iq2Var = new iq2(context, getResourceProvider(), b2);
        this.S = iq2Var;
        iq2Var.setAlpha(0.0f);
        this.S.setVisibility(8);
        omb ombVar = new omb(context, this.S, 1, getResourceProvider());
        this.R = ombVar;
        ombVar.setAnimateLayoutChange(true);
        this.R.d.setTypeface(Typeface.DEFAULT);
        this.R.d.setTextSize(1, 16.0f);
        n9c.X(this.R.d, l8c.s6, getResourceProvider());
        this.R.addView(this.S, 0);
        omb ombVar2 = this.R;
        if (q17Var != null) {
            ombVar2.d.setText(xo6.M0(2131747746, null));
        } else {
            ombVar2.d.setText(xo6.M0(2131747735, null));
        }
        this.R.e(false, false);
        this.j0.addView(this.R, mgf.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.O.setOnScrollListener(new lk7(this, b3));
        if (q17Var == null) {
            w0();
        }
        if (this.u0) {
            View view = new View(context);
            this.g0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.g0.setTranslationY(cn.M(48.0f));
            this.j0.addView(this.g0, mgf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.d0 = frameLayout;
            n9c.h(i, null, frameLayout);
            this.d0.setVisibility(4);
            this.d0.setTranslationY(cn.M(48.0f));
            this.j0.addView(this.d0, mgf.e(-1, 48, 83));
            this.d0.setOnTouchListener(new x72((byte) 16));
            g14 g14Var = this.h0;
            if (g14Var != null) {
                g14Var.q();
            }
            this.h0 = new g14(context, this.j0, null, 1, false, null);
            this.h0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(pq7.v1(hwc.w0).I0())});
            this.h0.setHint(xo6.M0(2131754447, null));
            this.h0.v();
            t04 editText = this.h0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.d0.addView(this.h0, mgf.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.h0.setText(editable);
            }
            byte b4 = 9;
            this.h0.getEditText().addTextChangedListener(new os6(this, b4));
            if6 if6Var = new if6(b4, context, this);
            this.e0 = if6Var;
            if6Var.setFocusable(true);
            this.e0.setFocusableInTouchMode(true);
            this.e0.setVisibility(4);
            this.e0.setScaleX(0.2f);
            this.e0.setScaleY(0.2f);
            this.e0.setAlpha(0.0f);
            this.j0.addView(this.e0, mgf.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.i0 = new ImageView(context);
            this.i0.setBackgroundDrawable(l8c.g0(cn.M(56.0f), l8c.v0(null, l8c.M5, false), l8c.v0(null, l8c.N5, false)));
            this.i0.setImageResource(R.drawable.attach_send);
            this.i0.setImportantForAccessibility(2);
            n9c.s(this.i0, l8c.O5, null, PorterDuff.Mode.MULTIPLY);
            this.i0.setScaleType(ImageView.ScaleType.CENTER);
            this.i0.setOutlineProvider(new tk((byte) 7));
            this.e0.addView(this.i0, mgf.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.i0.setOnClickListener(new jx6(this, (byte) 19));
            this.i0.setOnLongClickListener(new av(this, (byte) 10));
            float M = cn.M(12.0f);
            TextPaint textPaint = this.l0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(cn.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.f0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.f0.setScaleX(0.2f);
            this.f0.setScaleY(0.2f);
            this.j0.addView(this.f0, mgf.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.X != 0) {
                this.h0.setVisibility(8);
            }
        }
        this.e = !(q17Var == null && z && !z) && this.M;
        this.O.setEmptyView(this.R);
        uo9 uo9Var4 = this.O;
        uo9Var4.a2 = true;
        uo9Var4.b2 = false;
        u0(0);
        return this.fragmentView;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.s) {
            removeSelfFromStack(true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new p9c(this.j0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.y0));
        arrayList.add(new p9c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.y0));
        arrayList.add(new p9c(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.z0));
        arrayList.add(new p9c(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.z0));
        arrayList.add(new p9c(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.A0));
        arrayList.add(new p9c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.z0));
        t7 t7Var = this.T;
        arrayList.add(new p9c(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.z0));
        arrayList.add(new p9c(this.O, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, this.y0));
        arrayList.add(new p9c(this.O, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (o9c) null, l8c.R9));
        return arrayList;
    }

    public final int i0(int i, Object obj) {
        boolean z = obj instanceof a27;
        Object valueOf = z ? Integer.valueOf(((a27) obj).C) : obj instanceof e27 ? ((e27) obj).B : null;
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
                ((a27) obj).e();
            } else if (obj instanceof e27) {
                ((e27) obj).e();
            }
            this.B0.X(i);
        }
        return indexOf;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return cn.B(l8c.v0(null, l8c.U6, false)) > 0.721f;
    }

    public final void j0() {
        this.n.clear();
        ta2 ta2Var = this.P;
        if (ta2Var != null) {
            ta2Var.f();
        }
        this.R.e(false, true);
        o0();
    }

    public final yo8 k0(int i) {
        int childCount = this.O.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.O.getChildAt(i2);
            if (childAt instanceof yo8) {
                yo8 yo8Var = (yo8) childAt;
                int intValue = ((Integer) yo8Var.getTag()).intValue();
                q17 q17Var = this.N;
                if (q17Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= q17Var.e.size())) {
                    if (intValue == i) {
                        return yo8Var;
                    }
                }
            }
        }
        return null;
    }

    public final /* synthetic */ void l0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        pq7.v1(this.currentAccount).o4(tL_contacts_resolvedPeer.users, false);
        pq7.v1(this.currentAccount).h4(tL_contacts_resolvedPeer.chats, false);
        et7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.K;
        this.K = null;
        p0(str, "", z, false);
    }

    public final void m0(View view, Object obj) {
        boolean z = i0(-1, obj) == -1;
        if (view instanceof aya) {
            ((aya) view).b(this.c.contains(Integer.valueOf(((a27) this.N.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        u0(z ? 1 : 2);
        this.w0.n();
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
            this.R.d.setText(xo6.M0(2131747735, null));
        } else {
            this.R.d.setText(xo6.a0("NoResultFoundFor", null, 2131747732, this.w));
        }
        w0();
    }

    public final void o0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(dg9.m(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        g14 g14Var = this.h0;
        if (g14Var == null || !g14Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        g14Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        j38.f(this.currentAccount).n(this, j38.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        g14 g14Var = this.h0;
        if (g14Var != null) {
            g14Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        uo9 uo9Var = this.O;
        if (uo9Var == null) {
            return;
        }
        if (!this.h0.e) {
            uo9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.O.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        ta2 ta2Var = this.P;
        if (ta2Var != null) {
            ta2Var.f();
        }
        g14 g14Var = this.h0;
        if (g14Var != null) {
            g14Var.v();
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
        cn.I3(t7Var.getSearchField());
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
        pq7 v1 = pq7.v1(this.currentAccount);
        pq7 v12 = pq7.v1(this.currentAccount);
        TLObject f2 = v1.f2(z ? v12.u3 : v12.v3);
        if (!(f2 instanceof TLRPC.User)) {
            if (!z2 || this.J) {
                return;
            }
            this.J = true;
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            pq7 v13 = pq7.v1(this.currentAccount);
            tLMethod_contacts_resolveUsername.username = z ? v13.u3 : v13.v3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_contacts_resolveUsername, new vb1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) f2;
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.query = str == null ? "" : str;
        tLMethod_messages_getInlineBotResults.bot = pq7.v1(this.currentAccount).t1(user);
        tLMethod_messages_getInlineBotResults.offset = str2;
        yx1 yx1Var = this.Y;
        if (yx1Var != null) {
            long a = yx1Var.a();
            if (km3.B(a)) {
                tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tLMethod_messages_getInlineBotResults.peer = getMessagesController().m1(a);
            }
        } else {
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.H + 1;
        this.H = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getInlineBotResults, new ko7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    public final void q0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.w0 == null || this.W) {
            return;
        }
        g14 g14Var = this.h0;
        if (g14Var != null && g14Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof a27) {
                ((a27) obj).a = this.h0.getText().toString();
            } else if (obj instanceof e27) {
                ((e27) obj).I = this.h0.getText().toString();
            }
        }
        this.W = true;
        this.w0.L(i, false, z);
        if (this.X != 2) {
            eq8 eq8Var = this.w0;
            if (eq8Var == null || eq8Var.f()) {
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
                    cn.x1(this.h0.getEditText());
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
                    this.d0.setTranslationY(z ? 0.0f : cn.M(48.0f));
                    this.g0.setTranslationY(z ? 0.0f : cn.M(48.0f));
                    if (!z) {
                        this.d0.setVisibility(4);
                        this.e0.setVisibility(4);
                    }
                    return true;
                }
                this.o0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                if6 if6Var = this.e0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(if6Var, (Property<if6, Float>) property, z ? 1.0f : 0.2f));
                if6 if6Var2 = this.e0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(if6Var2, (Property<if6, Float>) property2, z ? 1.0f : 0.2f));
                if6 if6Var3 = this.e0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(if6Var3, (Property<if6, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.d0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : cn.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.g0, (Property<View, Float>) property4, z ? 0.0f : cn.M(48.0f)));
                this.o0.playTogether(arrayList);
                this.o0.setInterpolator(new DecelerateInterpolator());
                this.o0.setDuration(180L);
                this.o0.addListener(new yp4((byte) 20, this, z));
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
                boolean z = childAt instanceof yo8;
                q17 q17Var = this.N;
                ArrayList arrayList = this.c;
                if (z) {
                    yo8 yo8Var = (yo8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (q17Var != null) {
                        yo8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((a27) q17Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        yo8Var.setNum(this.e ? arrayList.indexOf(((e27) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof aya) {
                    ((aya) childAt).b(arrayList.indexOf(Integer.valueOf(((a27) q17Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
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
        this.f0.setPivotX(cn.M(21.0f));
        this.f0.setPivotY(cn.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.f0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void w0() {
        String str;
        ta2 ta2Var = this.P;
        if (ta2Var != null) {
            ta2Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.R.e(true, true);
        } else {
            this.R.e(false, true);
        }
    }
}
