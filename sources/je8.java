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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class je8 extends e implements zr7 {
    public int E;
    public final boolean F;
    public boolean G;
    public String H;
    public int I;
    public boolean J;
    public final as6 K;
    public lc9 L;
    public p30 M;
    public fe8 N;
    public s8b O;
    public in2 P;
    public r7 Q;
    public a8 R;
    public int S;
    public boolean T;
    public final byte U;
    public final bw1 V;
    public sd9 W;
    public byte X;
    public boolean Y;
    public boolean Z;
    public final boolean a;
    public FrameLayout a0;
    public final HashMap b;
    public z56 b0;
    public final ArrayList c;
    public tb c0;
    public Editable d;
    public View d0;
    public boolean e;
    public nw3 e0;
    public final ArrayList f;
    public ImageView f0;
    public ee8 g0;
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
    public he8 t0;
    public ie8 u0;
    public final int v0;
    public String w;
    public final int w0;
    public String x;
    public final int x0;
    public int y;
    public final de8 y0;

    /* JADX WARN: Multi-variable type inference failed */
    public je8(int i, as6 as6Var, HashMap hashMap, ArrayList arrayList, int i2, boolean z, bw1 bw1Var, boolean z2) {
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
        this.y0 = new de8(this);
        this.K = as6Var;
        this.b = hashMap;
        this.c = arrayList;
        this.a = i;
        this.U = i2;
        this.V = bw1Var;
        this.F = z;
        this.s0 = z2;
        if (as6Var == null) {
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
            this.v0 = wtb.lh;
            this.w0 = wtb.Yg;
            this.x0 = wtb.Zg;
        } else {
            this.v0 = wtb.h5;
            this.w0 = wtb.j5;
            this.x0 = wtb.I5;
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(wtb.da));
    }

    public final int b0(int i, Object obj) {
        boolean z = obj instanceof ks6;
        Object valueOf = z ? Integer.valueOf(((ks6) obj).C) : obj instanceof os6 ? ((os6) obj).B : null;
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
                ((ks6) obj).e();
            } else if (obj instanceof os6) {
                ((os6) obj).e();
            }
            this.y0.X(i);
        }
        return indexOf;
    }

    public final void c0() {
        this.n.clear();
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
        }
        this.O.e(false, true);
        h0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        this.Z = false;
        org.telegram.ui.ActionBar.a aVar = this.actionBar;
        int i = this.v0;
        uub.h(i, null, aVar);
        org.telegram.ui.ActionBar.a aVar2 = this.actionBar;
        int i2 = this.w0;
        uub.l(aVar2, 5, i2, null);
        byte b = 1;
        uub.l(this.actionBar, 1, i2, null);
        byte b2 = 3;
        uub.l(this.actionBar, 3, this.x0, null);
        this.actionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.a;
        as6 as6Var = this.K;
        if (as6Var != null) {
            this.actionBar.setTitle(as6Var.c);
        } else if (!z) {
            this.actionBar.setTitle(of6.M0(2131745476, null));
        } else if (z) {
            this.actionBar.setTitle(of6.M0(2131745479, null));
        }
        this.actionBar.setActionBarMenuOnItemClick(new xv5(this, (byte) 20));
        if (this.m0) {
            r7 a = this.actionBar.w().a(0, R.drawable.ic_ab_other);
            a.setSubMenuDelegate(new bo4((Object) this, (byte) 25));
            this.R = a.e(1, R.drawable.msg_list, of6.M0(2131745060, null));
            a.e(2, R.drawable.msg_openin, of6.M0(2131747510, null));
        }
        if (as6Var == null) {
            r7 a2 = this.actionBar.w().a(0, R.drawable.outline_header_search);
            a2.N();
            a2.I = new zm0(this);
            this.Q = a2;
            EditTextBoldCursor searchField = a2.getSearchField();
            uub.X(searchField, i2, null);
            uub.v(searchField, i2, null);
            uub.D(searchField, wtb.Me, null);
            if (!z) {
                this.Q.setSearchFieldHint(of6.M0(2131745476, null));
            } else if (z) {
                this.Q.setSearchFieldHint(of6.M0(2131745479, null));
            }
        }
        ee8 ee8Var = new ee8(this, context);
        this.g0 = ee8Var;
        uub.h(i, null, ee8Var);
        this.fragmentView = this.g0;
        lc9 lc9Var = new lc9(context, null);
        this.L = lc9Var;
        lc9Var.setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(50.0f));
        this.L.setClipToPadding(false);
        this.L.setHorizontalScrollBarEnabled(false);
        this.L.setVerticalScrollBarEnabled(false);
        this.L.setItemAnimator(null);
        this.L.setLayoutAnimation(null);
        lc9 lc9Var2 = this.L;
        fe8 fe8Var = new fe8(4);
        this.N = fe8Var;
        lc9Var2.setLayoutManager(fe8Var);
        byte b3 = 12;
        this.N.O = new as1(this, b3);
        this.g0.addView(this.L, sye.e(-1, -1, 51));
        lc9 lc9Var3 = this.L;
        p30 p30Var = new p30(this, context, b3);
        this.M = p30Var;
        lc9Var3.setAdapter(p30Var);
        uub.H(this.L, i, null);
        this.L.setOnItemClickListener(new uj4(this, (byte) 18));
        if (this.I != 1) {
            this.L.setOnItemLongClickListener(new ce8(this, b2));
        }
        sd9 sd9Var = new sd9(new fj4((Object) this, (byte) 24));
        this.W = sd9Var;
        if (this.I != 1) {
            this.L.F.add(sd9Var);
        }
        in2 in2Var = new in2(context, getResourceProvider(), b2);
        this.P = in2Var;
        in2Var.setAlpha(0.0f);
        this.P.setVisibility(8);
        s8b s8bVar = new s8b(context, this.P, 1, getResourceProvider());
        this.O = s8bVar;
        s8bVar.setAnimateLayoutChange(true);
        this.O.d.setTypeface(Typeface.DEFAULT);
        this.O.d.setTextSize(1, 16.0f);
        uub.X(this.O.d, wtb.y6, getResourceProvider());
        this.O.addView(this.P, 0);
        s8b s8bVar2 = this.O;
        if (as6Var != null) {
            s8bVar2.d.setText(of6.M0(2131747898, null));
        } else {
            s8bVar2.d.setText(of6.M0(2131747887, null));
        }
        this.O.e(false, false);
        this.g0.addView(this.O, sye.d(-1, -1.0f, 51, 0.0f, 126.0f, 0.0f, 0.0f));
        this.L.setOnScrollListener(new lu7(this, b));
        if (as6Var == null) {
            o0();
        }
        if (this.r0) {
            View view = new View(context);
            this.d0 = view;
            view.setBackgroundResource(R.drawable.header_shadow_reverse);
            this.d0.setTranslationY(ol.M(48.0f));
            this.g0.addView(this.d0, sye.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
            FrameLayout frameLayout = new FrameLayout(context);
            this.a0 = frameLayout;
            uub.h(i, null, frameLayout);
            this.a0.setVisibility(4);
            this.a0.setTranslationY(ol.M(48.0f));
            this.g0.addView(this.a0, sye.e(-1, 48, 83));
            this.a0.setOnTouchListener(new d12((byte) 20));
            nw3 nw3Var = this.e0;
            if (nw3Var != null) {
                nw3Var.q();
            }
            this.e0 = new nw3(context, this.g0, null, 1, false, null);
            this.e0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(yg7.s1(xgc.t0).H0())});
            this.e0.setHint(of6.M0(2131754447, null));
            this.e0.v();
            zv3 editText = this.e0.getEditText();
            editText.setMaxLines(1);
            editText.setSingleLine(true);
            this.a0.addView(this.e0, sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 84.0f, 0.0f));
            Editable editable = this.d;
            if (editable != null) {
                this.e0.setText(editable);
            }
            this.e0.getEditText().addTextChangedListener(new ol6(this, (byte) 6));
            byte b4 = 9;
            z56 z56Var = new z56(b4, context, this);
            this.b0 = z56Var;
            z56Var.setFocusable(true);
            this.b0.setFocusableInTouchMode(true);
            this.b0.setVisibility(4);
            this.b0.setScaleX(0.2f);
            this.b0.setScaleY(0.2f);
            this.b0.setAlpha(0.0f);
            this.g0.addView(this.b0, sye.d(60, 60.0f, 85, 0.0f, 0.0f, 12.0f, 10.0f));
            this.f0 = new ImageView(context);
            this.f0.setBackgroundDrawable(wtb.h0(ol.M(56.0f), wtb.w0(null, wtb.S5, false), wtb.w0(null, wtb.T5, false)));
            this.f0.setImageResource(R.drawable.attach_send);
            this.f0.setImportantForAccessibility(2);
            uub.s(this.f0, wtb.U5, null, PorterDuff.Mode.MULTIPLY);
            this.f0.setScaleType(ImageView.ScaleType.CENTER);
            this.f0.setOutlineProvider(new fj(b4));
            this.b0.addView(this.f0, sye.d(56, 56.0f, 51, 2.0f, 0.0f, 0.0f, 0.0f));
            this.f0.setOnClickListener(new nv7(this, (byte) 13));
            this.f0.setOnLongClickListener(new lt(this, b4));
            float M = ol.M(12.0f);
            TextPaint textPaint = this.i0;
            textPaint.setTextSize(M);
            textPaint.setTypeface(ol.o());
            tb tbVar = new tb((byte) 26, context, this);
            this.c0 = tbVar;
            tbVar.setAlpha(0.0f);
            this.c0.setScaleX(0.2f);
            this.c0.setScaleY(0.2f);
            this.g0.addView(this.c0, sye.d(42, 24.0f, 85, 0.0f, 0.0f, -2.0f, 9.0f));
            if (this.U != 0) {
                this.e0.setVisibility(8);
            }
        }
        this.e = !(as6Var == null && z && !z) && this.J;
        this.L.setEmptyView(this.O);
        lc9 lc9Var4 = this.L;
        lc9Var4.X1 = true;
        lc9Var4.Y1 = false;
        n0(0);
        return this.fragmentView;
    }

    public final cd8 d0(int i) {
        int childCount = this.L.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = this.L.getChildAt(i2);
            if (childAt instanceof cd8) {
                cd8 cd8Var = (cd8) childAt;
                int intValue = ((Integer) cd8Var.getTag()).intValue();
                as6 as6Var = this.K;
                if (as6Var == null ? !(intValue < 0 || intValue >= this.f.size()) : !(intValue < 0 || intValue >= as6Var.e.size())) {
                    if (intValue == i) {
                        return cd8Var;
                    }
                }
            }
        }
        return null;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.s) {
            removeSelfFromStack(true);
        }
    }

    public final /* synthetic */ void e0(TLObject tLObject, boolean z) {
        TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
        yg7.s1(this.currentAccount).i4(tL_contacts_resolvedPeer.users, false);
        yg7.s1(this.currentAccount).b4(tL_contacts_resolvedPeer.chats, false);
        oj7.a0(this.currentAccount).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
        String str = this.H;
        this.H = null;
        i0(str, "", z, false);
    }

    public final void f0(View view, Object obj) {
        boolean z = b0(-1, obj) == -1;
        if (view instanceof nka) {
            ((nka) view).b(this.c.contains(Integer.valueOf(((ks6) this.K.e.get(((Integer) view.getTag()).intValue())).C)), true);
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
            this.O.d.setText(of6.M0(2131747887, null));
        } else {
            this.O.d.setText(of6.a0("NoResultFoundFor", null, 2131747884, this.w));
        }
        o0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new wub(this.g0, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.v0));
        arrayList.add(new wub(this.actionBar, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.v0));
        arrayList.add(new wub(this.actionBar, 64, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.w0));
        arrayList.add(new wub(this.actionBar, 128, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.w0));
        arrayList.add(new wub(this.actionBar, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.x0));
        arrayList.add(new wub(this.actionBar, TLObject.FLAG_27, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.w0));
        r7 r7Var = this.Q;
        arrayList.add(new wub(r7Var != null ? r7Var.getSearchField() : null, 16777216, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.w0));
        arrayList.add(new wub(this.L, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, this.v0));
        arrayList.add(new wub(this.L, 0, new Class[]{View.class}, (Paint) null, (Drawable[]) null, (vub) null, wtb.X9));
        return arrayList;
    }

    public final void h0() {
        SharedPreferences.Editor edit = a.b.getSharedPreferences("web_recent_search", 0).edit();
        edit.clear();
        edit.putInt("count", this.n.size());
        int size = this.n.size();
        for (int i = 0; i < size; i++) {
            edit.putString(cn9.k(i, "recent"), (String) this.n.get(i));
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
        yg7 s1 = yg7.s1(this.currentAccount);
        yg7 s12 = yg7.s1(this.currentAccount);
        TLObject c2 = s1.c2(z ? s12.p3 : s12.q3);
        if (!(c2 instanceof TLRPC.User)) {
            if (!z2 || this.G) {
                return;
            }
            this.G = true;
            TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
            yg7 s13 = yg7.s1(this.currentAccount);
            tL_contacts_resolveUsername.username = z ? s13.p3 : s13.q3;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_contacts_resolveUsername, new q91((byte) 10, this, z));
            return;
        }
        TLRPC.User user = (TLRPC.User) c2;
        TLRPC.TL_messages_getInlineBotResults tL_messages_getInlineBotResults = new TLRPC.TL_messages_getInlineBotResults();
        tL_messages_getInlineBotResults.query = str == null ? "" : str;
        tL_messages_getInlineBotResults.bot = yg7.s1(this.currentAccount).q1(user);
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
        this.y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getInlineBotResults, new te7(this, str, i, z, user));
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(this.y, this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return ol.B(wtb.w0(null, wtb.a7, false)) > 0.721f;
    }

    public final void j0(int i, boolean z) {
        HashMap hashMap = this.b;
        if (hashMap.isEmpty() || this.t0 == null || this.T) {
            return;
        }
        nw3 nw3Var = this.e0;
        if (nw3Var != null && nw3Var.a.length() > 0) {
            Object obj = hashMap.get(this.c.get(0));
            if (obj instanceof ks6) {
                ((ks6) obj).a = this.e0.getText().toString();
            } else if (obj instanceof os6) {
                ((os6) obj).I = this.e0.getText().toString();
            }
        }
        this.T = true;
        this.t0.s(i, false, z);
        if (this.U != 2) {
            he8 he8Var = this.t0;
            if (he8Var == null || he8Var.d()) {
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
                    ol.u1(this.e0.getEditText());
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
                    this.a0.setTranslationY(z ? 0.0f : ol.M(48.0f));
                    this.d0.setTranslationY(z ? 0.0f : ol.M(48.0f));
                    if (!z) {
                        this.a0.setVisibility(4);
                        this.b0.setVisibility(4);
                    }
                    return true;
                }
                this.l0 = new AnimatorSet();
                ArrayList arrayList = new ArrayList();
                z56 z56Var = this.b0;
                Property property = View.SCALE_X;
                arrayList.add(ObjectAnimator.ofFloat(z56Var, (Property<z56, Float>) property, z ? 1.0f : 0.2f));
                z56 z56Var2 = this.b0;
                Property property2 = View.SCALE_Y;
                arrayList.add(ObjectAnimator.ofFloat(z56Var2, (Property<z56, Float>) property2, z ? 1.0f : 0.2f));
                z56 z56Var3 = this.b0;
                Property property3 = View.ALPHA;
                arrayList.add(ObjectAnimator.ofFloat(z56Var3, (Property<z56, Float>) property3, z ? 1.0f : 0.0f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property2, z ? 1.0f : 0.2f));
                arrayList.add(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) property3, z ? 1.0f : 0.0f));
                FrameLayout frameLayout = this.a0;
                Property property4 = View.TRANSLATION_Y;
                arrayList.add(ObjectAnimator.ofFloat(frameLayout, (Property<FrameLayout, Float>) property4, z ? 0.0f : ol.M(48.0f)));
                arrayList.add(ObjectAnimator.ofFloat(this.d0, (Property<View, Float>) property4, z ? 0.0f : ol.M(48.0f)));
                this.l0.playTogether(arrayList);
                this.l0.setInterpolator(new DecelerateInterpolator());
                this.l0.setDuration(180L);
                this.l0.addListener(new zh4((byte) 21, this, z));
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
                boolean z = childAt instanceof cd8;
                as6 as6Var = this.K;
                ArrayList arrayList = this.c;
                if (z) {
                    cd8 cd8Var = (cd8) childAt;
                    Integer num = (Integer) childAt.getTag();
                    if (as6Var != null) {
                        cd8Var.setNum(this.e ? arrayList.indexOf(Integer.valueOf(((ks6) as6Var.e.get(num.intValue())).C)) : -1);
                    } else {
                        cd8Var.setNum(this.e ? arrayList.indexOf(((os6) this.f.get(num.intValue())).B) : -1);
                    }
                } else if (childAt instanceof nka) {
                    ((nka) childAt).b(arrayList.indexOf(Integer.valueOf(((ks6) as6Var.e.get(((Integer) childAt.getTag()).intValue())).C)) != 0, false);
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
        this.c0.setPivotX(ol.M(21.0f));
        this.c0.setPivotY(ol.M(12.0f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_X, i == 1 ? 1.1f : 0.9f, 1.0f), ObjectAnimator.ofFloat(this.c0, (Property<tb, Float>) View.SCALE_Y, i == 1 ? 1.1f : 0.9f, 1.0f));
        animatorSet.setInterpolator(new OvershootInterpolator());
        animatorSet.setDuration(180L);
        animatorSet.start();
    }

    public final void o0() {
        String str;
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
        }
        if (this.r || (this.n.size() > 0 && ((str = this.w) == null || TextUtils.isEmpty(str)))) {
            this.O.e(true, true);
        } else {
            this.O.e(false, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        nw3 nw3Var = this.e0;
        if (nw3Var == null || !nw3Var.e) {
            return super.onBackPressed(z);
        }
        if (!z) {
            return false;
        }
        nw3Var.m(true);
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        ds7.f(this.currentAccount).b(this, ds7.s);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        ds7.f(this.currentAccount).n(this, ds7.s);
        if (this.y != 0) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.y, true);
            this.y = 0;
        }
        nw3 nw3Var = this.e0;
        if (nw3Var != null) {
            nw3Var.q();
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPanTranslationUpdate(float f) {
        lc9 lc9Var = this.L;
        if (lc9Var == null) {
            return;
        }
        if (!this.e0.e) {
            lc9Var.setTranslationY(f);
        } else {
            this.fragmentView.setTranslationY(f);
            this.L.setTranslationY(0.0f);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        p30 p30Var = this.M;
        if (p30Var != null) {
            p30Var.f();
        }
        nw3 nw3Var = this.e0;
        if (nw3Var != null) {
            nw3Var.v();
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
        ol.F3(r7Var.getSearchField());
    }
}
