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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ud8 extends e implements kr7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final hr6 K;
    public ub9 L;
    public c30 M;
    public qd8 N;
    public a8b O;
    public um2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final ov1 V;
    public dd9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public f56 b0;
    public final ArrayList c;
    public sb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public tv3 e0;
    public final ArrayList f;
    public ImageView f0;
    public pd8 g0;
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
    public sd8 t0;
    public td8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final od8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public ud8(int i, hr6 hr6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, ov1 ov1Var, boolean z2) {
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
        this.y0 = new od8(this);
        this.K = hr6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = ov1Var;
        this.F = z;
        this.s0 = z2;
        if (hr6Var == null) {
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
            this.v0 = etb.lh;
            this.w0 = etb.Yg;
            this.x0 = etb.Zg;
        } else {
            this.v0 = etb.h5;
            this.w0 = etb.j5;
            this.x0 = etb.I5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.da));
    }

    public final int b0(int i, Object obj) {
        boolean z = obj instanceof rr6;
        Object valueOf = z ? Integer.valueOf(((rr6) obj).C) : obj instanceof vr6 ? ((vr6) obj).B : null;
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
                ((rr6) obj).e();
            } else if (obj instanceof vr6) {
                ((vr6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    public final void c0() {
        this.n.clear();
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        cub.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        cub.l(aVar2, 5, i2, null);
        byte b = 1;
        cub.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        cub.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        hr6 hr6Var = this.K;
        if (hr6Var != null) {
            this.actionBar.setTitle(hr6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(ue6.M0(2131745476, null));
        } else if (z) {
            this.actionBar.setTitle(ue6.M0(2131745479, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new dv5(this, (byte) 20));
        if (this.m0) {
            r7 a = this.actionBar.x().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new th4((Object) this, (byte) 27));
            this.R = a.e(1, R.drawable.msg_list, ue6.M0(2131745060, null));
            a.e(2, R.drawable.msg_openin, ue6.M0(2131747510, null));
        }
        if (hr6Var == null) {
            r7 a2 = this.actionBar.x().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new nm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            cub.X(searchField, i2, null);
            cub.v(searchField, i2, null);
            cub.D(searchField, etb.Me, null);
            if (!z) {
                this.Q.setSearchFieldHint(ue6.M0(2131745476, null));
            } else if (z) {
                this.Q.setSearchFieldHint(ue6.M0(2131745479, null));
            }
        }
        pd8 pd8Var = new pd8(this, context);
        this.g0 = pd8Var;
        cub.h(i, null, pd8Var);
        this.fragmentView = this.g0;
        ub9 ub9Var = new ub9(context, null);
        this.L = ub9Var;
        ub9Var.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        ub9 ub9Var2 = this.L;
        qd8 qd8Var = new qd8(4);
        this.N = qd8Var;
        ub9Var2.setLayoutManager(qd8Var);
        byte b3 = 12;
        this.N.O = new nr1(this, b3);
        this.g0.addView(this.L, vxe.e(-1, -1, 51));
        ub9 ub9Var3 = this.L;
        c30 c30Var = new c30(this, context, b3);
        this.M = c30Var;
        ub9Var3.setAdapter(c30Var);
        cub.H(this.L, i, null);
        this.L.setOnItemClickListener(new aj4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new nd8(this, b2));
        }
        dd9 dd9Var = new dd9(new li4((Object) this, (byte) 24));
        this.W = dd9Var;
        if (this.I != 1) {
            this.L.F.add(dd9Var);
        }
        um2 um2Var = new um2(context, getResourceProvider(), b2);
        this.P = um2Var;
        um2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        a8b a8bVar = new a8b(context, this.P, 1, getResourceProvider());
        this.O = a8bVar;
        a8bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        cub.X(this.O.d, etb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        a8b a8bVar2 = this.O;
        if (hr6Var != null) {
            a8bVar2.d.setText(ue6.M0(2131747898, null));
        } else {
            a8bVar2.d.setText(ue6.M0(2131747887, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, vxe.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new wt7(this, b));
        if (hr6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.d0, vxe.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            cub.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(gl.M(48.0f));
            this.g0.addView(this.a0, vxe.e(-1, 48, 83));
            this.a0.setOnTouchListener(new q02((byte) 20));
            tv3 tv3Var = this.e0;
            if (tv3Var != null) {
                tv3Var.q();
            }
            this.e0 = new tv3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(fg7.s1(dgc.t0).H0())});
            this.e0.setHint(ue6.M0(2131754447, null));
            this.e0.v();
            fv3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, vxe.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new uk6(this, (byte) 6));
            byte b4 = 9;
            f56 f56Var = new f56(b4, context, this);
            this.b0 = f56Var;
            f56Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, vxe.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(etb.h0(gl.M(56.0f), etb.w0(null, etb.S5, false), etb.w0(null, etb.T5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            cub.s(this.f0, etb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new xi(b4));
            this.b0.addView(this.f0, vxe.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new yu7(this, (byte) 13));
            this.f0.setOnLongClickListener(new xs(this, b4));
            float M = gl.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(gl.o());
            sb sbVar = new sb((byte) 26, context, this);
            this.c0 = sbVar;
            sbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, vxe.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(hr6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        ub9 ub9Var4 = this.L;
        ub9Var4.X1 = true;
        ub9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final nc8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof nc8) {
                nc8 nc8Var = (nc8) childAt;
                int intValue = ((Integer) nc8Var.getTag()).intValue();
                hr6 hr6Var = this.K;
                if (hr6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= hr6Var.e.size())) {
                    if (intValue == i) {
                        return nc8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.s) {
            removeSelfFromStack(true);
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        fg7.s1(this.currentAccount).j4(tL_contacts_resolvedPeer.users, false);
        fg7.s1(this.currentAccount).c4(tL_contacts_resolvedPeer.chats, false);
        vi7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z = b0(-1, obj) == -1;
        if (view instanceof yja) {
            ((yja) view).b(this.c.contains(Integer.valueOf(((rr6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
        }
        n0(z ? 1 : 2);
        this.t0.b();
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
            this.O.d.setText(ue6.M0(2131747887, null));
        } else {
            this.O.d.setText(ue6.a0("NoResultFoundFor", null, 2131747884, this.w));
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eub(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.v0));
        arrayList.add(new eub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.v0));
        arrayList.add(new eub(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.w0));
        arrayList.add(new eub(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.w0));
        arrayList.add(new eub(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.x0));
        arrayList.add(new eub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.w0));
        r7 r7Var = this.Q;
        arrayList.add(new eub(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.w0));
        arrayList.add(new eub(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, this.v0));
        arrayList.add(new eub(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (dub) null, etb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(nm9.j(i, "recent"), (String) this.n.get(i));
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
        fg7 s1 = fg7.s1(this.currentAccount);
        fg7 s12 = fg7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.p3 : s12.q3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            fg7 s13 = fg7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.p3 : s13.q3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new e91((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = fg7.s1(this.currentAccount).q1(user);
        tL_messages_getInlineBotResults.offset = str2;
        ov1 ov1Var = this.V;
        if (ov1Var != null) {
            long a = ov1Var.a();
            if (bh3.B(a)) {
                tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
            } else {
                tL_messages_getInlineBotResults.peer = getMessagesController().j1(a);
            }
        } else {
            tL_messages_getInlineBotResults.peer = new TLRPC.TL_inputPeerEmpty();
        }
        int i = this.E + 1;
        this.E = i;
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new be7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return gl.B(etb.w0(null, etb.a7, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        tv3 tv3Var = this.e0;
        if (tv3Var != null && tv3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof rr6) {
                ((rr6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof vr6) {
                ((vr6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.s(i, false, z);
        if (this.U != 2) {
            sd8 sd8Var = this.t0;
            if (sd8Var == null || sd8Var.d()) {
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
                    gl.u1(this.e0.getEditText());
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
                    this.a0.setTranslationY(z ? 0.0f : gl.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : gl.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                f56 f56Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(f56Var, (Property<f56, Float>) property, z ? 1.0f : 0.2f));
                f56 f56Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(f56Var2, (Property<f56, Float>) property2, z ? 1.0f : 0.2f));
                f56 f56Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(f56Var3, (Property<f56, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<sb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<sb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<sb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : gl.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : gl.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new eh4((byte) 21, this, z));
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
                boolean z = childAt instanceof nc8;
                hr6 hr6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    nc8 nc8Var = (nc8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (hr6Var != null) {
                        nc8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((rr6) hr6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        nc8Var.setNum(this.e ? arrayList.indexOf(((vr6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof yja) {
                    ((yja) childAt).b(arrayList.indexOf(Integer.valueOf(((rr6) hr6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
                }
            }
        }
    }

    public final void n0(int i) {
        int size = this.b.size();
        sb sbVar = this.c0;
        if (size == 0) {
            sbVar.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            l0(false, i != 0);
            return;
        }
        sbVar.invalidate();
        if (l0(true, i != 0) || i == 0) {
            this.c0.setPivotX(0.0f);
            this.c0.setPivotY(0.0f);
            return;
        }
        this.c0.setPivotX(gl.M(21.0f));
        this.c0.setPivotY(gl.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<sb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<sb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void o0() {
        String str;
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var = this.e0;
        if (tv3Var == null || !tv3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        tv3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        or7.f(this.currentAccount).n(this, or7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        tv3 tv3Var = this.e0;
        if (tv3Var != null) {
            tv3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        ub9 ub9Var = this.L;
        if (ub9Var == null) {
            return;
        }
        if (!this.e0.e) {
            ub9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        c30 c30Var = this.M;
        if (c30Var != null) {
            c30Var.f();
        }
        tv3 tv3Var = this.e0;
        if (tv3Var != null) {
            tv3Var.v();
        }
        r7 r7Var = this.Q;
        if (r7Var != null) {
            r7Var.G(true);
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
        r7 r7Var;
        if (!z || (r7Var = this.Q) == null) {
            return;
        }
        gl.F3(r7Var.getSearchField());
    }
}
