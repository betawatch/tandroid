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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sf8 extends e implements nt7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final ms6 K;
    public td9 L;
    public q30 M;
    public of8 N;
    public gab O;
    public in2 P;
    public s7 Q;
    public b8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final bw1 V;
    public ye9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public k66 b0;
    public final ArrayList c;
    public tb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public pw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public nf8 g0;
    public final HashMap h;
    public byte h0;
    public final TextPaint i0;
    public final RectF j0;
    public final Paint k0;
    public AnimatorSet l0;
    public boolean m0;
    public final ArrayList n;
    public n8 n0;
    public ActionBarPopupWindow$ActionBarPopupWindowLayout o0;
    public b8[] p0;
    public String q0;
    public boolean r;
    public boolean r0;
    public boolean s;
    public final boolean s0;
    public qf8 t0;
    public rf8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final mf8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public sf8(int i, ms6 ms6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, bw1 bw1Var, boolean z2) {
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
        this.y0 = new mf8(this);
        this.K = ms6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = bw1Var;
        this.F = z;
        this.s0 = z2;
        if (ms6Var == null) {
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
            this.v0 = lvb.lh;
            this.w0 = lvb.Yg;
            this.x0 = lvb.Zg;
        } else {
            this.v0 = lvb.h5;
            this.w0 = lvb.j5;
            this.x0 = lvb.I5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.da));
    }

    public final int b0(int i, Object obj) {
        boolean z = obj instanceof ws6;
        Object valueOf = z ? Integer.valueOf(((ws6) obj).C) : obj instanceof at6 ? ((at6) obj).B : null;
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
                ((ws6) obj).e();
            } else if (obj instanceof at6) {
                ((at6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    public final void c0() {
        this.n.clear();
        q30 q30Var = this.M;
        if (q30Var != null) {
            q30Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        jwb.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        jwb.l(aVar2, 5, i2, null);
        jwb.l(this.actionBar, 1, i2, null);
        byte b = 3;
        jwb.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        ms6 ms6Var = this.K;
        if (ms6Var != null) {
            this.actionBar.setTitle(ms6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(ag6.M0(2131745433, null));
        } else if (z) {
            this.actionBar.setTitle(ag6.M0(2131745436, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new hw5(this, (byte) 20));
        byte b2 = 2;
        if (this.m0) {
            s7 a = this.actionBar.w().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new qj4((Object) this, (byte) 24));
            this.R = a.e(1, R.drawable.msg_list, ag6.M0(2131745017, null));
            a.e(2, R.drawable.msg_openin, ag6.M0(2131747470, null));
        }
        if (ms6Var == null) {
            s7 a2 = this.actionBar.w().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new an0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            jwb.X(searchField, i2, null);
            jwb.v(searchField, i2, null);
            jwb.D(searchField, lvb.Me, null);
            if (!z) {
                this.Q.setSearchFieldHint(ag6.M0(2131745433, null));
            } else if (z) {
                this.Q.setSearchFieldHint(ag6.M0(2131745436, null));
            }
        }
        nf8 nf8Var = new nf8(this, context);
        this.g0 = nf8Var;
        jwb.h(i, null, nf8Var);
        this.fragmentView = this.g0;
        td9 td9Var = new td9(context, null);
        this.L = td9Var;
        td9Var.setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        td9 td9Var2 = this.L;
        of8 of8Var = new of8(4);
        this.N = of8Var;
        td9Var2.setLayoutManager(of8Var);
        byte b3 = 12;
        this.N.O = new as1(this, b3);
        this.g0.addView(this.L, j0f.e(-1, -1, 51));
        td9 td9Var3 = this.L;
        q30 q30Var = new q30(this, context, b3);
        this.M = q30Var;
        td9Var3.setAdapter(q30Var);
        jwb.H(this.L, i, null);
        this.L.setOnItemClickListener(new fk4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new lf8(this, b));
        }
        ye9 ye9Var = new ye9(new ap3(this));
        this.W = ye9Var;
        if (this.I != 1) {
            this.L.F.add(ye9Var);
        }
        in2 in2Var = new in2(context, getResourceProvider(), b);
        this.P = in2Var;
        in2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        gab gabVar = new gab(context, this.P, 1, getResourceProvider());
        this.O = gabVar;
        gabVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        jwb.X(this.O.d, lvb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        gab gabVar2 = this.O;
        if (ms6Var != null) {
            gabVar2.d.setText(ag6.M0(2131747858, null));
        } else {
            gabVar2.d.setText(ag6.M0(2131747847, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, j0f.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new qr7(this, b2));
        if (ms6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(pl.M(48.0f));
            this.g0.addView(this.d0, j0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            jwb.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(pl.M(48.0f));
            this.g0.addView(this.a0, j0f.e(-1, 48, 83));
            this.a0.setOnTouchListener(new d12((byte) 20));
            pw3 pw3Var = this.e0;
            if (pw3Var != null) {
                pw3Var.q();
            }
            this.e0 = new pw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(kh7.s1(nic.t0).H0())});
            this.e0.setHint(ag6.M0(2131754447, null));
            this.e0.v();
            bw3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new am6(this, (byte) 6));
            byte b4 = 9;
            k66 k66Var = new k66(b4, context, this);
            this.b0 = k66Var;
            k66Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, j0f.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(lvb.h0(pl.M(56.0f), lvb.w0(null, lvb.S5, false), lvb.w0(null, lvb.T5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            jwb.s(this.f0, lvb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new gj(b4));
            this.b0.addView(this.f0, j0f.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new is7(this, (byte) 14));
            this.f0.setOnLongClickListener(new mt(this, b4));
            float M = pl.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(pl.o());
            tb tbVar = new tb((byte) 26, context, this);
            this.c0 = tbVar;
            tbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, j0f.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(ms6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        td9 td9Var4 = this.L;
        td9Var4.X1 = true;
        td9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final le8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof le8) {
                le8 le8Var = (le8) childAt;
                int intValue = ((Integer) le8Var.getTag()).intValue();
                ms6 ms6Var = this.K;
                if (ms6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= ms6Var.e.size())) {
                    if (intValue == i) {
                        return le8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.s) {
            removeSelfFromStack(true);
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        kh7.s1(this.currentAccount).k4(tL_contacts_resolvedPeer.users, false);
        kh7.s1(this.currentAccount).d4(tL_contacts_resolvedPeer.chats, false);
        ak7.a0(this.currentAccount).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z = b0(-1, obj) == -1;
        if (view instanceof vla) {
            ((vla) view).b(this.c.contains(Integer.valueOf(((ws6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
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
            this.O.d.setText(ag6.M0(2131747847, null));
        } else {
            this.O.d.setText(ag6.a0("NoResultFoundFor", null, 2131747844, this.w));
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lwb(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.v0));
        arrayList.add(new lwb(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.v0));
        arrayList.add(new lwb(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.w0));
        arrayList.add(new lwb(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.w0));
        arrayList.add(new lwb(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.x0));
        arrayList.add(new lwb(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.w0));
        s7 s7Var = this.Q;
        arrayList.add(new lwb(s7Var != null ? s7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.w0));
        arrayList.add(new lwb(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, this.v0));
        arrayList.add(new lwb(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (kwb) null, lvb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(io9.j(i, "recent"), (String) this.n.get(i));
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
        kh7 s1 = kh7.s1(this.currentAccount);
        kh7 s12 = kh7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.r3 : s12.s3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            kh7 s13 = kh7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.r3 : s13.s3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new r91((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = kh7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        bw1 bw1Var = this.V;
        if (bw1Var != null) {
            long a = bw1Var.a();
            if (uh3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new ff7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return pl.B(lvb.w0(null, lvb.a7, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        pw3 pw3Var = this.e0;
        if (pw3Var != null && pw3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof ws6) {
                ((ws6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof at6) {
                ((at6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.r(i, false, z);
        if (this.U != 2) {
            qf8 qf8Var = this.t0;
            if (qf8Var == null || qf8Var.d()) {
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
                    pl.v1(this.e0.getEditText());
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
                    this.a0.setTranslationY(z ? 0.0f : pl.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : pl.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                k66 k66Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(k66Var, (Property<k66, Float>) property, z ? 1.0f : 0.2f));
                k66 k66Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(k66Var2, (Property<k66, Float>) property2, z ? 1.0f : 0.2f));
                k66 k66Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(k66Var3, (Property<k66, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : pl.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : pl.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new ki4((byte) 21, this, z));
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
                boolean z = childAt instanceof le8;
                ms6 ms6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    le8 le8Var = (le8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (ms6Var != null) {
                        le8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((ws6) ms6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        le8Var.setNum(this.e ? arrayList.indexOf(((at6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof vla) {
                    ((vla) childAt).b(arrayList.indexOf(Integer.valueOf(((ws6) ms6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void n0(int i) {
        int size = this.b.size();
        tb tbVar = this.c0;
        if (size == 0) {
            tbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            l0(false, i != 0);
            return;
        }
        tbVar.invalidate();
        if (l0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(pl.M(21.0f));
        this.c0.setPivotY(pl.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void o0() {
        String str;
        q30 q30Var = this.M;
        if (q30Var != null) {
            q30Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        pw3 pw3Var = this.e0;
        if (pw3Var == null || !pw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        pw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        rt7.f(this.currentAccount).b(this, rt7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        rt7.f(this.currentAccount).n(this, rt7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        pw3 pw3Var = this.e0;
        if (pw3Var != null) {
            pw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        td9 td9Var = this.L;
        if (td9Var == null) {
            return;
        }
        if (!this.e0.e) {
            td9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        q30 q30Var = this.M;
        if (q30Var != null) {
            q30Var.f();
        }
        pw3 pw3Var = this.e0;
        if (pw3Var != null) {
            pw3Var.v();
        }
        s7 s7Var = this.Q;
        if (s7Var != null) {
            s7Var.G(true);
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
        s7 s7Var;
        if (!z || (s7Var = this.Q) == null) {
            return;
        }
        pl.G3(s7Var.getSearchField());
    }
}
