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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rj8 extends e implements tw7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final mv6 K;
    public bi9 L;
    public o82 M;
    public nj8 N;
    public teb O;
    public bo2 P;
    public t7 Q;
    public c8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final zv1 V;
    public gj9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public bm6 b0;
    public final ArrayList c;
    public wb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public nx3 e0;
    public final ArrayList f;
    public ImageView f0;
    public mj8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public o8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public c8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public pj8 t0;
    public qj8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final lj8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public rj8(int i, mv6 mv6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, zv1 zv1Var, boolean z2) {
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
        this.y0 = new lj8(this);
        this.K = mv6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = zv1Var;
        this.F = z;
        this.s0 = z2;
        if (mv6Var == null) {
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
            this.v0 = p0c.dh;
            this.w0 = p0c.Qg;
            this.x0 = p0c.Rg;
        } else {
            this.v0 = p0c.b5;
            this.w0 = p0c.d5;
            this.x0 = p0c.C5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.X9));
    }

    public final int b0(int i, Object obj) {
        boolean z = obj instanceof xv6;
        Object valueOf = z ? Integer.valueOf(((xv6) obj).C) : obj instanceof bw6 ? ((bw6) obj).B : null;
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
            m0();
        }
        if (i >= 0) {
            if (z) {
                ((xv6) obj).e();
            } else if (obj instanceof bw6) {
                ((bw6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    public final void c0() {
        this.n.clear();
        o82 o82Var = this.M;
        if (o82Var != null) {
            o82Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        r1c.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        r1c.l(aVar2, 5, i2, null);
        byte b = 1;
        r1c.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        r1c.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        mv6 mv6Var = this.K;
        if (mv6Var != null) {
            this.actionBar.setTitle(mv6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(wi6.M0(2131745351, null));
        } else if (z) {
            this.actionBar.setTitle(wi6.M0(2131745354, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new bz5(this, (byte) 21));
        if (this.m0) {
            t7 a = this.actionBar.w().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new gm3((Object) this, (byte) 28));
            this.R = a.e(1, R.drawable.msg_list, wi6.M0(2131744929, null));
            a.e(2, R.drawable.msg_openin, wi6.M0(2131747389, null));
        }
        if (mv6Var == null) {
            t7 a2 = this.actionBar.w().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new jn0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            r1c.X(searchField, i2, null);
            r1c.v(searchField, i2, null);
            r1c.D(searchField, p0c.Ge, null);
            if (!z) {
                this.Q.setSearchFieldHint(wi6.M0(2131745351, null));
            } else if (z) {
                this.Q.setSearchFieldHint(wi6.M0(2131745354, null));
            }
        }
        mj8 mj8Var = new mj8(this, context);
        this.g0 = mj8Var;
        r1c.h(i, null, mj8Var);
        this.fragmentView = this.g0;
        bi9 bi9Var = new bi9(context, null);
        this.L = bi9Var;
        bi9Var.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        bi9 bi9Var2 = this.L;
        nj8 nj8Var = new nj8(4);
        this.N = nj8Var;
        bi9Var2.setLayoutManager(nj8Var);
        this.N.O = new es0(this, (byte) 13);
        this.g0.addView(this.L, o6f.e(-1, -1, 51));
        bi9 bi9Var3 = this.L;
        o82 o82Var = new o82(this, context, (byte) 11);
        this.M = o82Var;
        bi9Var3.setAdapter(o82Var);
        r1c.H(this.L, i, null);
        this.L.setOnItemClickListener(new wk4(this, (byte) 19));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new kj8(this, b2));
        }
        gj9 gj9Var = new gj9(new wh8(this, b));
        this.W = gj9Var;
        if (this.I != 1) {
            this.L.k(gj9Var);
        }
        bo2 bo2Var = new bo2(context, getResourceProvider(), b2);
        this.P = bo2Var;
        bo2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        teb tebVar = new teb(context, this.P, 1, getResourceProvider());
        this.O = tebVar;
        tebVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        r1c.X(this.O.d, p0c.s6, getResourceProvider());
        this.O.addView(this.P, 0);
        teb tebVar2 = this.O;
        if (mv6Var != null) {
            tebVar2.d.setText(wi6.M0(2131747777, null));
        } else {
            tebVar2.d.setText(wi6.M0(2131747766, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, o6f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new eq7(this, b2));
        if (mv6Var == null) {
            p0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.d0, o6f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            r1c.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(bm.M(48.0f));
            this.g0.addView(this.a0, o6f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new s52((byte) 16));
            nx3 nx3Var = this.e0;
            if (nx3Var != null) {
                nx3Var.q();
            }
            byte b3 = 8;
            this.e0 = new nx3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(pk7.u1(znc.t0).H0())});
            this.e0.setHint(wi6.M0(2131754447, null));
            this.e0.v();
            zw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new fn6(this, b3));
            bm6 bm6Var = new bm6(b3, context, this);
            this.b0 = bm6Var;
            bm6Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, o6f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(p0c.g0(bm.M(56.0f), p0c.v0(null, p0c.M5, false), p0c.v0(null, p0c.N5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            r1c.s(this.f0, p0c.O5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            byte b4 = 9;
            this.f0.setOutlineProvider(new sj(b4));
            this.b0.addView(this.f0, o6f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new v17(this, (byte) 18));
            this.f0.setOnLongClickListener(new yt(this, b4));
            float M = bm.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(bm.o());
            wb wbVar = new wb((byte) 26, context, this);
            this.c0 = wbVar;
            wbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, o6f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(mv6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        bi9 bi9Var4 = this.L;
        bi9Var4.X1 = true;
        bi9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final li8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof li8) {
                li8 li8Var = (li8) childAt;
                int intValue = ((Integer) li8Var.getTag()).intValue();
                mv6 mv6Var = this.K;
                if (mv6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= mv6Var.e.size())) {
                    if (intValue == i) {
                        return li8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.s) {
            removeSelfFromStack(true);
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        pk7.u1(this.currentAccount).m4(tL_contacts_resolvedPeer.users, false);
        pk7.u1(this.currentAccount).f4(tL_contacts_resolvedPeer.chats, false);
        en7.a0(this.currentAccount).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z = b0(-1, obj) == -1;
        if (view instanceof jqa) {
            ((jqa) view).b(this.c.contains(Integer.valueOf(((xv6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        n0(z ? 1 : 2);
        this.t0.h();
    }

    public final void g0(EditTextBoldCursor editTextBoldCursor) {
        if (editTextBoldCursor.getText().length() == 0) {
            return;
        }
        String obj = editTextBoldCursor.getText().toString();
        this.f.clear();
        this.h.clear();
        this.s = true;
        i0(obj, "", this.a, true);
        this.w = obj;
        if (obj.length() == 0) {
            this.w = null;
            this.O.d.setText(wi6.M0(2131747766, null));
        } else {
            this.O.d.setText(wi6.a0("NoResultFoundFor", null, 2131747763, this.w));
        }
        p0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new t1c(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.v0));
        arrayList.add(new t1c(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.v0));
        arrayList.add(new t1c(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.w0));
        arrayList.add(new t1c(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.w0));
        arrayList.add(new t1c(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.x0));
        arrayList.add(new t1c(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.w0));
        t7 t7Var = this.Q;
        arrayList.add(new t1c(t7Var != null ? t7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.w0));
        arrayList.add(new t1c(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, this.v0));
        arrayList.add(new t1c(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (s1c) null, p0c.R9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(nu9.k(i, "recent"), (String) this.n.get(i));
        }
        edit.commit();
    }

    public final void i0(String str, String str2, boolean z, boolean z2) {
        if (this.r) {
            this.r = false;
            if (this.y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
                this.y = 0;
            }
        }
        this.H = str;
        this.r = true;
        pk7 u1 = pk7.u1(this.currentAccount);
        pk7 u12 = pk7.u1(this.currentAccount);
        TLObject e2 = u1.e2(z ? u12.r3 : u12.s3);
        if (!(e2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLMethod_contacts_resolveUsername tLMethod_contacts_resolveUsername = new TLMethod_contacts_resolveUsername();
            pk7 u13 = pk7.u1(this.currentAccount);
            tLMethod_contacts_resolveUsername.username = z ? u13.r3 : u13.s3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_contacts_resolveUsername, new ca1((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) e2;
        TLMethod_messages_getInlineBotResults tLMethod_messages_getInlineBotResults = new TLMethod_messages_getInlineBotResults();
        tLMethod_messages_getInlineBotResults.query = str == null ? "" : str;
        tLMethod_messages_getInlineBotResults.bot = pk7.u1(this.currentAccount).s1(user);
        tLMethod_messages_getInlineBotResults.offset = str2;
        zv1 zv1Var = this.V;
        if (zv1Var != null) {
            long a = zv1Var.a();
            if (qi3.B(a)) {
                tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tLMethod_messages_getInlineBotResults.peer = getMessagesController().l1(a);
            }
        } else {
            tLMethod_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getInlineBotResults, new ii7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return bm.B(p0c.v0(null, p0c.U6, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        nx3 nx3Var = this.e0;
        if (nx3Var != null && nx3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof xv6) {
                ((xv6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof bw6) {
                ((bw6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.q(i, false, z);
        if (this.U != 2) {
            pj8 pj8Var = this.t0;
            if (pj8Var == null || pj8Var.d()) {
                finishFragment();
            }
        }
    }

    public final void k0(int i, boolean z) {
        this.I = i;
        this.J = z;
        if (i <= 0 || !this.a) {
            return;
        }
        this.I = 1;
    }

    public final boolean l0(boolean z, boolean z2) {
        if (this.e0 != null) {
            if (z != (this.a0.getTag() != null)) {
                AnimatorSet animatorSet = this.l0;
                if (animatorSet != null) {
                    animatorSet.cancel();
                }
                this.a0.setTag(z ? 1 : null);
                if (this.e0.getEditText().isFocused()) {
                    bm.x1(this.e0.getEditText());
                }
                this.e0.m(true);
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
                    this.a0.setTranslationY(z ? 0.0f : bm.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : bm.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                bm6 bm6Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(bm6Var, (Property<bm6, Float>) property, z ? 1.0f : 0.2f));
                bm6 bm6Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(bm6Var2, (Property<bm6, Float>) property2, z ? 1.0f : 0.2f));
                bm6 bm6Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(bm6Var3, (Property<bm6, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : bm.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : bm.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new xk4((byte) 20, this, z));
                this.l0.start();
                return true;
            }
        }
        return false;
    }

    public final void m0() {
        if (this.e) {
            int childCount = this.L.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = this.L.getChildAt(i);
                boolean z = childAt instanceof li8;
                mv6 mv6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    li8 li8Var = (li8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (mv6Var != null) {
                        li8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((xv6) mv6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        li8Var.setNum(this.e ? arrayList.indexOf(((bw6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof jqa) {
                    ((jqa) childAt).b(arrayList.indexOf(Integer.valueOf(((xv6) mv6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void n0(int i) {
        int size = this.b.size();
        wb wbVar = this.c0;
        if (size == 0) {
            wbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            l0(false, i != 0);
            return;
        }
        wbVar.invalidate();
        if (l0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(bm.M(21.0f));
        this.c0.setPivotY(bm.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<wb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nx3 nx3Var = this.e0;
        if (nx3Var == null || !nx3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nx3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        xw7.f(this.currentAccount).n(this, xw7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        nx3 nx3Var = this.e0;
        if (nx3Var != null) {
            nx3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        bi9 bi9Var = this.L;
        if (bi9Var == null) {
            return;
        }
        if (!this.e0.e) {
            bi9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        o82 o82Var = this.M;
        if (o82Var != null) {
            o82Var.f();
        }
        nx3 nx3Var = this.e0;
        if (nx3Var != null) {
            nx3Var.v();
        }
        t7 t7Var = this.Q;
        if (t7Var != null) {
            t7Var.G(true);
            if (!TextUtils.isEmpty(this.q0)) {
                this.Q.P(this.q0, false);
                this.q0 = null;
                g0(this.Q.getSearchField());
            }
            getParentActivity().getWindow().setSoftInputMode(32);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        t7 t7Var;
        if (!z || (t7Var = this.Q) == null) {
            return;
        }
        bm.I3(t7Var.getSearchField());
    }

    public final void p0() {
        String str;
        o82 o82Var = this.M;
        if (o82Var != null) {
            o82Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }
}
