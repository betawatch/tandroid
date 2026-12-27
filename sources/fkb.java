// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fkb extends e implements m28 {
    public final ArrayList A0;
    public final ArrayList B0;
    public final ArrayList C0;
    public boolean D0;
    public boolean E0;
    public tjb F0;
    public gob G0;
    public sjb H;
    public int H0;
    public sjb I;
    public final e2b I0;
    public sjb J;
    public e4f J0;
    public ckb K;
    public PorterDuffColorFilter K0;
    public sjb L;
    public int L0;
    public sjb M;
    public sjb N;
    public sjb O;
    public sjb P;
    public sjb Q;
    public final ArrayList R;
    public final ArrayList S;
    public final ArrayList T;
    public final ArrayList U;
    public vb2 V;
    public gjb W;
    public vh6 X;
    public final hs Y;
    public ti9 Z;
    public TLRPC.ChatFull a;
    public ljb a0;
    public final long b;
    public hjb b0;
    public boolean c;
    public jz c0;
    public sjb d;
    public fi0 d0;
    public sjb e;
    public LinearLayout e0;
    public bkb f;
    public final boolean f0;
    public final boolean g0;
    public sjb h;
    public final boolean h0;
    public long i0;
    public long j0;
    public final df[] k0;
    public ejb l0;
    public qj1 m0;
    public sjb n;
    public im1 n0;
    public View o0;
    public FrameLayout p0;
    public bp0 q0;
    public sjb r;
    public final boolean r0;
    public sjb s;
    public lw6 s0;
    public FrameLayout t0;
    public hb5[] u0;
    public int v0;
    public sjb w;
    public final SparseIntArray w0;
    public sjb x;
    public final SparseIntArray x0;
    public sjb y;
    public final ArrayList y0;
    public final ArrayList z0;

    public fkb(Bundle bundle) {
        super(bundle);
        this.R = new ArrayList();
        this.S = new ArrayList();
        this.T = new ArrayList();
        this.U = new ArrayList();
        this.Y = new hs(50);
        this.k0 = new df[1];
        this.v0 = -1;
        this.w0 = new SparseIntArray();
        this.x0 = new SparseIntArray();
        this.y0 = new ArrayList();
        this.z0 = new ArrayList();
        this.A0 = new ArrayList();
        this.B0 = new ArrayList();
        this.C0 = new ArrayList();
        this.E0 = true;
        this.I0 = new e2b((Object) this, (byte) 2);
        long j = bundle.getLong("chat_id");
        this.b = j;
        this.f0 = bundle.getBoolean("is_megagroup", false);
        this.g0 = bundle.getBoolean("start_from_boosts", false);
        this.h0 = bundle.getBoolean("start_from_monetization", false);
        this.r0 = bundle.getBoolean("only_boosts", false);
        this.a = getMessagesController().P0(j);
    }

    public static e m0(TLRPC.Chat chat, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", chat.id);
        bundle.putBoolean("is_megagroup", chat.megagroup);
        bundle.putBoolean("start_from_boosts", z);
        TLRPC.ChatFull P0 = wp7.w1(aee.w0).P0(chat.id);
        return (P0 == null || !(P0.can_view_stats || P0.can_view_stars_revenue)) ? new fr0(-chat.id) : new fkb(bundle);
    }

    public static nn1 n0(JSONObject jSONObject, int i, boolean z) {
        if (i == 0) {
            return new nn1(jSONObject);
        }
        if (i == 1) {
            return new iw3(jSONObject);
        }
        if (i == 2) {
            j8b j8bVar = new j8b(jSONObject);
            int length = ((mn1) j8bVar.d.get(0)).a.length;
            int size = j8bVar.d.size();
            j8bVar.l = new long[length];
            int i2 = 0;
            while (true) {
                long[] jArr = j8bVar.l;
                if (i2 >= length) {
                    j8bVar.m = new si4(jArr);
                    return j8bVar;
                }
                jArr[i2] = 0;
                for (int i3 = 0; i3 < size; i3++) {
                    long[] jArr2 = j8bVar.l;
                    jArr2[i2] = jArr2[i2] + ((mn1) j8bVar.d.get(i3)).a[i2];
                }
                i2++;
            }
        } else {
            if (i != 4) {
                return null;
            }
            n8b n8bVar = new n8b(jSONObject);
            if (z) {
                long[] jArr3 = new long[n8bVar.d.size()];
                int[] iArr = new int[n8bVar.d.size()];
                long j = 0;
                for (int i4 = 0; i4 < n8bVar.d.size(); i4++) {
                    int length2 = n8bVar.a.length;
                    for (int i5 = 0; i5 < length2; i5++) {
                        long j2 = ((mn1) n8bVar.d.get(i4)).a[i5];
                        jArr3[i4] = jArr3[i4] + j2;
                        if (j2 == 0) {
                            iArr[i4] = iArr[i4] + 1;
                        }
                    }
                    j += jArr3[i4];
                }
                ArrayList arrayList = new ArrayList();
                for (int i6 = 0; i6 < n8bVar.d.size(); i6++) {
                    if (jArr3[i6] / j < 0.01d && iArr[i6] > n8bVar.a.length / 2.0f) {
                        arrayList.add((mn1) n8bVar.d.get(i6));
                    }
                }
                int size2 = arrayList.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj = arrayList.get(i7);
                    i7++;
                    n8bVar.d.remove((mn1) obj);
                }
            }
            int length3 = ((mn1) n8bVar.d.get(0)).a.length;
            int size3 = n8bVar.d.size();
            n8bVar.l = new long[length3];
            int i8 = 0;
            while (true) {
                long[] jArr4 = n8bVar.l;
                if (i8 >= length3) {
                    new si4(jArr4);
                    return n8bVar;
                }
                jArr4[i8] = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    long[] jArr5 = n8bVar.l;
                    jArr5[i8] = jArr5[i8] + ((mn1) n8bVar.d.get(i9)).a[i8];
                }
                i8++;
            }
        }
    }

    public static sjb o0(TL_stats.StatsGraph statsGraph, String str, int i, boolean z) {
        long[] jArr;
        long[] jArr2;
        if (statsGraph == null || (statsGraph instanceof TL_stats.TL_statsGraphError)) {
            return null;
        }
        sjb sjbVar = new sjb(str, i);
        sjbVar.m = z;
        if (statsGraph instanceof TL_stats.TL_statsGraph) {
            try {
                nn1 n0 = n0(new JSONObject(((TL_stats.TL_statsGraph) statsGraph).json.data), i, z);
                sjbVar.d = n0;
                if (n0 != null) {
                    n0.h = statsGraph.rate;
                }
                sjbVar.g = ((TL_stats.TL_statsGraph) statsGraph).zoom_token;
                if (n0 == null || (jArr2 = n0.a) == null || jArr2.length < 2) {
                    sjbVar.l = true;
                }
                if (i == 4 && n0 != null && (jArr = n0.a) != null && jArr.length > 0) {
                    long j = jArr[jArr.length - 1];
                    sjbVar.e = new n8b(n0, j);
                    sjbVar.c = j;
                    return sjbVar;
                }
            } catch (JSONException e) {
                e.printStackTrace();
                return null;
            }
        } else if (statsGraph instanceof TL_stats.TL_statsGraphAsync) {
            sjbVar.f = ((TL_stats.TL_statsGraphAsync) statsGraph).token;
        }
        return sjbVar;
    }

    public static void v0(sjb sjbVar, ArrayList arrayList, ird irdVar) {
        nn1 nn1Var;
        if (sjbVar == null || (nn1Var = sjbVar.d) == null) {
            return;
        }
        ArrayList arrayList2 = nn1Var.d;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            mn1 mn1Var = (mn1) obj;
            int i2 = mn1Var.g;
            if (i2 >= 0) {
                if (!fqd.e1(i2)) {
                    fqd.z1(mn1Var.g, fqd.I == fqd.J ? mn1Var.i : mn1Var.h, false);
                    fqd.Zl[mn1Var.g] = mn1Var.h;
                }
                arrayList.add(new jrd((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, irdVar, mn1Var.g));
            }
        }
    }

    public final void A0() {
        gjb gjbVar;
        gjb gjbVar2;
        gjb gjbVar3;
        gjb gjbVar4;
        gjb gjbVar5 = this.W;
        if (gjbVar5 != null) {
            int childCount = gjbVar5.getChildCount();
            int i = 0;
            int i2 = 0;
            while (true) {
                gjbVar = this.W;
                if (i2 >= childCount) {
                    break;
                }
                w0(gjbVar.getChildAt(i2));
                i2++;
            }
            int hiddenChildCount = gjbVar.getHiddenChildCount();
            int i3 = 0;
            while (true) {
                gjbVar2 = this.W;
                if (i3 >= hiddenChildCount) {
                    break;
                }
                w0(gjbVar2.Z(i3));
                i3++;
            }
            int cachedChildCount = gjbVar2.getCachedChildCount();
            int i4 = 0;
            while (true) {
                gjbVar3 = this.W;
                if (i4 >= cachedChildCount) {
                    break;
                }
                w0(gjbVar3.S(i4));
                i4++;
            }
            int attachedScrapChildCount = gjbVar3.getAttachedScrapChildCount();
            while (true) {
                gjbVar4 = this.W;
                if (i >= attachedScrapChildCount) {
                    break;
                }
                w0(gjbVar4.R(i));
                i++;
            }
            gjbVar4.getRecycledViewPool().a();
        }
        fi0 fi0Var = this.d0;
        if (fi0Var != null) {
            fi0Var.b = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B0() {
        boolean z;
        float f;
        if (this.o0 == null || this.p0 == null) {
            return;
        }
        im1 im1Var = this.n0;
        if (im1Var != null && im1Var.getParent() == this.l0) {
            im1 im1Var2 = this.n0;
            if (im1Var2.getVisibility() == 0 && im1Var2.b1.getVisibility() != 0) {
                z = true;
                if (z) {
                    f = 0.0f;
                } else {
                    float x = this.n0.getX();
                    float width = this.n0.getWidth();
                    f = width > 0.0f ? Math.max(0.0f, Math.min(this.l0.getWidth(), x + width) - Math.max(0.0f, x)) / width : 0.0f;
                    this.p0.setTranslationX(this.l0.getX() + x);
                    this.p0.setTranslationY(this.n0.getY() + this.l0.getY());
                }
                this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
                bp0 bp0Var = this.q0;
                this.o0.setTranslationY((-(1.0f - ((bp0Var != null ? bp0Var.e : 0.0f) * f))) * an.M(44.0f));
            }
        }
        z = false;
        if (z) {
        }
        this.p0.setVisibility((z || f <= 0.0f) ? 4 : 0);
        bp0 bp0Var2 = this.q0;
        this.o0.setTranslationY((-(1.0f - ((bp0Var2 != null ? bp0Var2.e : 0.0f) * f))) * an.M(44.0f));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(fqd.j7));
        hashSet.add(Integer.valueOf(fqd.p6));
        hashSet.add(Integer.valueOf(fqd.o6));
        hashSet.add(Integer.valueOf(fqd.g6));
        hashSet.add(Integer.valueOf(fqd.A6));
        hashSet.add(Integer.valueOf(fqd.ak));
        hashSet.add(Integer.valueOf(fqd.r6));
        hashSet.add(Integer.valueOf(fqd.V6));
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.b5));
        hashSet.add(Integer.valueOf(fqd.Mj));
        hashSet.add(Integer.valueOf(fqd.Lj));
        hashSet.add(Integer.valueOf(fqd.Kj));
        hashSet.add(Integer.valueOf(fqd.Jj));
        hashSet.add(Integer.valueOf(fqd.Ij));
        hashSet.add(Integer.valueOf(fqd.Hj));
        hashSet.add(Integer.valueOf(fqd.d5));
        hashSet.add(Integer.valueOf(fqd.u6));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        FrameLayout frameLayout;
        int i;
        int i2;
        boolean z;
        fkb fkbVar = this;
        byte b = 1;
        fkbVar.setHasOwnBackground(true);
        fkbVar.d0 = new fi0((bqd) null);
        wp7 w1 = wp7.w1(fkbVar.currentAccount);
        long j = fkbVar.b;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(j));
        TLRPC.ChatFull P0 = wp7.w1(fkbVar.currentAccount).P0(j);
        boolean z2 = P0 != null && P0.can_view_stats;
        boolean R = xg2.R(O0);
        boolean z3 = P0 != null && (P0.can_view_revenue || P0.can_view_stars_revenue);
        ArrayList arrayList = new ArrayList(3);
        if (z2) {
            arrayList.add(hb5.c(context, fkbVar.resourceProvider, gb5.N, 2131744345));
        }
        arrayList.add(hb5.c(context, fkbVar.resourceProvider, gb5.T, 2131753118));
        if (z3) {
            arrayList.add(hb5.c(context, fkbVar.resourceProvider, gb5.U, 2131748041));
        }
        fkbVar.u0 = (hb5[]) arrayList.toArray(new hb5[0]);
        lw6 lw6Var = new lw6(context, fkbVar.resourceProvider);
        fkbVar.s0 = lw6Var;
        lw6Var.setPadding(an.M(12.0f), an.M(12.0f), an.M(12.0f), an.M(12.0f));
        fkbVar.s0.setMaxWidth(an.M(344.0f));
        fkbVar.s0.setClipChildren(false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        fkbVar.t0 = frameLayout2;
        frameLayout2.setOnClickListener(new o30(b));
        fkbVar.t0.addView(fkbVar.s0, hyg.e(-1, 72, 81));
        fkbVar.t0.setClipToPadding(false);
        int i3 = 0;
        while (true) {
            hb5[] hb5VarArr = fkbVar.u0;
            if (i3 >= hb5VarArr.length) {
                break;
            }
            hb5 hb5Var = hb5VarArr[i3];
            hb5Var.setOnClickListener(new v0(fkbVar, i3, (byte) 28));
            fkbVar.s0.addView(fkbVar.u0[i3]);
            fkbVar.s0.j(hb5Var, true, false);
            i3++;
        }
        fkbVar.l0 = new ejb(fkbVar, fkbVar.getParentActivity());
        FrameLayout frameLayout3 = new FrameLayout(context);
        if (R) {
            qj1 qj1Var = new qj1(fkbVar, -j, fkbVar.getResourceProvider());
            fkbVar.m0 = qj1Var;
            qj1Var.J.setCaptureSectionsDecoratorAllowed(true);
            fkbVar.glassEngine.b(fkbVar.m0.J);
        }
        if (z3) {
            Activity parentActivity = fkbVar.getParentActivity();
            int i4 = fkbVar.currentAccount;
            long j2 = -j;
            bqd resourceProvider = fkbVar.getResourceProvider();
            frameLayout = frameLayout3;
            da5 da5Var = fkbVar.glassEngine;
            if (xg2.V(O0) && P0.can_view_revenue) {
                i2 = -1;
                z = true;
            } else {
                i2 = -1;
                z = false;
            }
            i = i2;
            im1 im1Var = new im1(parentActivity, fkbVar, i4, j2, resourceProvider, da5Var, z, P0.can_view_stars_revenue);
            fkbVar = fkbVar;
            fkbVar.n0 = im1Var;
            im1Var.a1.setCaptureSectionsDecoratorAllowed(true);
        } else {
            frameLayout = frameLayout3;
            i = -1;
        }
        boolean z4 = z2;
        FrameLayout frameLayout4 = frameLayout;
        fkbVar.l0.setAdapter(new fjb(fkbVar, z4, R, z3, frameLayout4));
        boolean z5 = fkbVar.r0;
        boolean z6 = R && !z5;
        fkbVar.c = z6;
        if (z6) {
            if (fkbVar.g0) {
                fkbVar.l0.setPosition(z4 ? 1 : 0);
            } else if (fkbVar.h0) {
                fkbVar.l0.setPosition(((z5 || !R) ? 0 : 1) + (z4 ? 1 : 0));
            }
        }
        fkbVar.x0(fkbVar.l0.getCurrentPosition(), false);
        FrameLayout frameLayout5 = new FrameLayout(fkbVar.getParentActivity());
        frameLayout5.addView(fkbVar.l0, hyg.g());
        View view = new View(context);
        fkbVar.o0 = view;
        frameLayout5.addView(view, hyg.e(i, 0, 48));
        FrameLayout frameLayout6 = new FrameLayout(context);
        fkbVar.p0 = frameLayout6;
        frameLayout6.setVisibility(4);
        frameLayout5.addView(fkbVar.p0, hyg.g());
        frameLayout5.addView(fkbVar.simpleActionBar);
        if (fkbVar.c) {
            fkbVar.setBulletinDelegate(new d10((byte) 12));
            fkbVar.t0.setBackground(fkbVar.getBaseSimpleGlass().d(fkbVar.t0));
            frameLayout5.addView(fkbVar.t0, hyg.e(i, -2, 80));
        }
        fkbVar.fragmentView = frameLayout5;
        gjb gjbVar = new gjb(fkbVar, context);
        fkbVar.W = gjbVar;
        gjbVar.setCaptureSectionsDecoratorAllowed(true);
        fkbVar.W.setSections(true);
        fkbVar.W.setClipToPadding(false);
        fkbVar.glassEngine.b(fkbVar.W);
        fkbVar.W.z1();
        LinearLayout linearLayout = new LinearLayout(context);
        fkbVar.e0 = linearLayout;
        linearLayout.setOrientation(1);
        ti9 ti9Var = new ti9(context);
        fkbVar.Z = ti9Var;
        ti9Var.setAutoRepeat(true);
        fkbVar.Z.f(R.raw.statistic_preload, q28.E1, q28.E1, null);
        fkbVar.Z.d();
        TextView textView = new TextView(context);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(an.o());
        int i5 = fqd.xj;
        hrd.X(textView, i5, null);
        textView.setTag(Integer.valueOf(i5));
        textView.setText(oo6.M0(2131748416, null));
        textView.setGravity(1);
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 15.0f);
        int i6 = fqd.yj;
        hrd.X(textView2, i6, null);
        textView2.setTag(Integer.valueOf(i6));
        textView2.setText(oo6.M0(2131748415, null));
        textView2.setGravity(1);
        fkbVar.e0.addView(fkbVar.Z, hyg.t(q28.E1, q28.E1, 1, 0, 0, 0, 20));
        fkbVar.e0.addView(textView, hyg.t(-2, -2, 1, 0, 0, 0, 10));
        fkbVar.e0.addView(textView2, hyg.r(-2, -2, 1));
        frameLayout4.addView(fkbVar.e0, hyg.d(q28.P3, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        ljb ljbVar = fkbVar.a0;
        if (ljbVar == null) {
            ljbVar = new ljb(fkbVar);
            fkbVar.a0 = ljbVar;
        }
        fkbVar.W.setAdapter(ljbVar);
        vh6 vh6Var = new vh6();
        fkbVar.X = vh6Var;
        fkbVar.W.setLayoutManager(vh6Var);
        fkbVar.b0 = new hjb();
        fkbVar.W.setItemAnimator(null);
        fkbVar.W.l(new obb(fkbVar, (byte) 3));
        fkbVar.W.setOnItemClickListener(new if9(fkbVar, (byte) 17));
        fkbVar.W.setOnItemLongClickListener(new djb(fkbVar));
        frameLayout4.addView(fkbVar.W);
        fkbVar.V = new vb2(context, null, false, null);
        TLRPC.Chat O02 = fkbVar.getMessagesController().O0(Long.valueOf(j));
        fkbVar.V.setChatAvatar(O02);
        fkbVar.simpleActionBar.setBackButtonDrawable(new yf0(false));
        fkbVar.simpleActionBar.setTitle(O02 == null ? "" : O02.title);
        fkbVar.simpleActionBar.setActionBarMenuOnItemClick(new t39(fkbVar, (byte) 16));
        fkbVar.V.i(fqd.v0(null, i5, false), fqd.v0(null, i6, false));
        boolean z7 = fkbVar.E0;
        e2b e2bVar = fkbVar.I0;
        if (z7) {
            fkbVar.e0.setAlpha(0.0f);
            an.i3(e2bVar, 500L);
            fkbVar.e0.setVisibility(0);
            fkbVar.W.setVisibility(8);
        } else {
            an.r(e2bVar);
            fkbVar.e0.setVisibility(8);
            fkbVar.W.setVisibility(0);
        }
        eo0 c = fkbVar.getBaseSimpleGlass().c.c(fkbVar.s0, d0g.g(fkbVar.resourceProvider), false);
        g09.s(c, an.M(28.0f), 7.666f);
        fkbVar.s0.setBackground(c);
        fkbVar.glassEngine.c(fkbVar.l0);
        wi0 baseSimpleGlass = fkbVar.getBaseSimpleGlass();
        ejb ejbVar = fkbVar.l0;
        o3b o3bVar = fkbVar.simpleActionBar;
        bqd bqdVar = fkbVar.resourceProvider;
        baseSimpleGlass.n = frameLayout5;
        baseSimpleGlass.o = ejbVar;
        baseSimpleGlass.a.c(ejbVar);
        baseSimpleGlass.l(frameLayout5, o3bVar, bqdVar);
        fkbVar.q0 = new bp0(0, new djb(fkbVar), c93.h, 380L, false);
        im1 im1Var2 = fkbVar.n0;
        byte b2 = 11;
        if (im1Var2 != null) {
            wi0 baseSimpleGlass2 = fkbVar.getBaseSimpleGlass();
            View view2 = im1Var2.d1.e;
            eo0 c2 = baseSimpleGlass2.c.c(view2, null, false);
            c2.q(d0g.m(im1Var2.q0));
            c2.r(an.M(9.66f));
            c2.s(an.M(18.0f));
            view2.setBackground(c2);
            View transactionTabs = fkbVar.n0.getTransactionTabs();
            ViewGroup.LayoutParams layoutParams = transactionTabs.getLayoutParams();
            an.F2(transactionTabs);
            fkbVar.p0.addView(transactionTabs, layoutParams);
            fkbVar.n0.setTabsPinnedChangedListener(new ubb(fkbVar, b2));
            fkbVar.q0.a(fkbVar.n0.i0, false);
        }
        frameLayout5.getViewTreeObserver().addOnPreDrawListener(new gc(fkbVar, b2));
        fkbVar.getBaseSimpleGlass().p = new qn3(fkbVar, frameLayout5, new ff(frameLayout5, (byte) 2), b);
        fkbVar.getBaseSimpleGlass().o = null;
        fkbVar.simpleActionBar.setBackground(null);
        fkbVar.o0.setBackground(fkbVar.getBaseSimpleGlass().b(fkbVar.o0));
        an.F2(fkbVar.V.e);
        frameLayout5.addView(fkbVar.V.e, hyg.e(42, 42, 53));
        fkbVar.l0();
        fkbVar.fragmentView.setBackgroundColor(fkbVar.getThemedColor(fqd.U6));
        fkbVar.F0 = new tjb(fkbVar.a0, fkbVar.X);
        return fkbVar.fragmentView;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList;
        int i3 = 0;
        if (i == q28.G5) {
            if (((gob) objArr[0]) == this.G0) {
                u0();
                z0();
                if (this.a0 != null) {
                    this.W.setItemAnimator(null);
                    this.F0.e();
                    return;
                }
                return;
            }
            return;
        }
        if (i == q28.Y2) {
            if (getParentLayout() != null) {
                TLRPC.Chat chat = (TLRPC.Chat) objArr[0];
                boolean booleanValue = ((Boolean) objArr[1]).booleanValue();
                List fragmentStack = getParentLayout().getFragmentStack();
                e eVar = fragmentStack.size() >= 2 ? (e) wr1.n(2, fragmentStack) : null;
                if (eVar instanceof bd2) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar, false);
                }
                List fragmentStack2 = getParentLayout().getFragmentStack();
                e eVar2 = fragmentStack2.size() >= 2 ? (e) wr1.n(2, fragmentStack2) : null;
                if (!booleanValue) {
                    finishFragment();
                    if (eVar2 instanceof ProfileActivity) {
                        tp0.f(eVar2, chat, false);
                        return;
                    }
                    return;
                }
                e eVar3 = fragmentStack2.size() >= 3 ? (e) wr1.n(3, fragmentStack2) : null;
                if (eVar2 instanceof ProfileActivity) {
                    ((ActionBarLayout) getParentLayout()).c0(eVar2, false);
                }
                finishFragment();
                if (eVar3 instanceof qx1) {
                    tp0.f(eVar3, chat, true);
                    return;
                }
                return;
            }
            return;
        }
        if (i != q28.C) {
            if (i == q28.V) {
                TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
                if (chatFull.id == this.b && this.a == null) {
                    this.a = chatFull;
                    t0();
                    return;
                }
                return;
            }
            return;
        }
        if (((Integer) objArr[10]).intValue() == this.classGuid) {
            ArrayList arrayList2 = (ArrayList) objArr[2];
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i4 = 0;
            while (true) {
                arrayList = this.y0;
                if (i4 >= size) {
                    break;
                }
                hh7 hh7Var = (hh7) arrayList2.get(i4);
                int i5 = this.w0.get(hh7Var.i1(), -1);
                if (i5 >= 0 && ((dkb) arrayList.get(i5)).b() == hh7Var.i1()) {
                    if (hh7Var.Z) {
                        arrayList3.add((dkb) arrayList.get(i5));
                    } else {
                        ((dkb) arrayList.get(i5)).b = hh7Var;
                    }
                }
                i4++;
            }
            arrayList.removeAll(arrayList3);
            ArrayList arrayList4 = this.z0;
            arrayList4.clear();
            int size2 = arrayList.size();
            while (true) {
                if (i3 >= size2) {
                    break;
                }
                dkb dkbVar = (dkb) arrayList.get(i3);
                if (dkbVar.b == null) {
                    this.v0 = dkbVar.b();
                    break;
                } else {
                    arrayList4.add(dkbVar);
                    i3++;
                }
            }
            if (arrayList4.size() < 20) {
                s0();
            }
            z0();
            if (this.a0 != null) {
                this.W.setItemAnimator(null);
                this.F0.e();
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        k30 k30Var = new k30(this, (byte) 19);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        arrayList.add(new jrd(this.W, 0, new Class[]{pn1.class}, new String[]{"textView"}, (Drawable[]) null, (ird) null, fqd.d5));
        if (this.f0) {
            while (i < 6) {
                v0(i == 0 ? this.d : i == 1 ? this.L : i == 2 ? this.M : i == 3 ? this.N : i == 4 ? this.O : this.P, arrayList, k30Var);
                i++;
            }
        } else {
            while (i < 12) {
                v0(i == 0 ? this.d : i == 1 ? this.h : i == 2 ? this.n : i == 3 ? this.r : i == 4 ? this.s : i == 5 ? this.w : i == 6 ? this.y : i == 7 ? this.e : i == 8 ? this.x : i == 9 ? this.H : i == 10 ? this.I : this.J, arrayList, k30Var);
                i++;
            }
        }
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return fr2.h(fqd.v0(null, fqd.X5, false)) > 0.699999988079071d;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        ejb ejbVar;
        if (motionEvent != null && this.n0 != null && (ejbVar = this.l0) != null) {
            View currentView = ejbVar.getCurrentView();
            im1 im1Var = this.n0;
            if (currentView == im1Var && im1Var.H((motionEvent.getX() - this.l0.getX()) - this.n0.getX(), (motionEvent.getY() - this.l0.getY()) - this.n0.getY())) {
                return false;
            }
        }
        ejb ejbVar2 = this.l0;
        if (ejbVar2 == null || (ejbVar2.b == 0 && ejbVar2.c == 1.0f)) {
            return super.isSwipeBackEnabled(motionEvent);
        }
        return false;
    }

    public final void k0() {
        jz jzVar = this.c0;
        if (jzVar != null) {
            jzVar.b = true;
        }
        int childCount = this.W.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.W.getChildAt(i);
            if (childAt instanceof rjb) {
                ((rjb) childAt).b.x0.d(false, true);
            }
        }
    }

    public final void l0() {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        if (this.o0 != null) {
            int M = an.M(44.0f) + a.getCurrentActionBarHeight() + this.mSystemInsets.b;
            ViewGroup.LayoutParams layoutParams = this.o0.getLayoutParams();
            if (layoutParams.height != M) {
                layoutParams.height = M;
                this.o0.setLayoutParams(layoutParams);
            }
            B0();
        }
        int M2 = this.c ? an.M(72.0f) : 0;
        an.A3(this.V.e, 0, ((a.getCurrentActionBarHeight() - an.M(42.0f)) / 2) + this.mSystemInsets.b, an.M(6.0f), 0);
        this.t0.setPadding(0, 0, 0, this.mSystemInsets.d);
        gjb gjbVar = this.W;
        if (gjbVar != null) {
            r26 r26Var = this.mSystemInsets;
            wi0.i(gjbVar, r26Var.b, r26Var.d, currentActionBarHeight, M2);
        }
        qj1 qj1Var = this.m0;
        if (qj1Var != null) {
            pn9 pn9Var = qj1Var.J;
            r26 r26Var2 = this.mSystemInsets;
            wi0.i(pn9Var, r26Var2.b, r26Var2.d, currentActionBarHeight, M2);
        }
        im1 im1Var = this.n0;
        if (im1Var != null) {
            r26 r26Var3 = this.mSystemInsets;
            int i = r26Var3.b;
            int i2 = r26Var3.d;
            im1Var.X0 = i;
            im1Var.Y0 = i2;
            im1Var.Z0 = M2;
            int z = w50.z(48.0f, i, -an.M(8.0f));
            int z2 = w50.z(48.0f, i2, -an.M(8.0f));
            qce qceVar = im1Var.a1;
            an.A3(qceVar, 0, z, 0, z2);
            qceVar.setPadding(qceVar.getPaddingLeft(), (a.getCurrentActionBarHeight() + i) - z, qceVar.getPaddingRight(), (i2 + M2) - z2);
            im1Var.A(-z, -z2);
            im1Var.C();
            im1Var.requestLayout();
            im1Var.invalidate();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        e4f e4fVar = this.J0;
        if (e4fVar != null) {
            e4fVar.a();
            this.J0 = null;
        }
        q28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        e4f e4fVar2 = new e4f(notificationCenter, this);
        e4fVar2.b(q28.C);
        e4fVar2.b(q28.V);
        e4fVar2.b(q28.Y2);
        e4fVar2.b(q28.G5);
        this.J0 = e4fVar2;
        nob S1 = getMessagesController().S1();
        long j = this.b;
        gob z = S1.z(2, -1, -j, true);
        this.G0 = z;
        if (z != null) {
            this.H0 = z.o();
        }
        if (this.a != null) {
            t0();
        } else {
            wp7.w1(this.currentAccount).j3(this.classGuid, j, true);
        }
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        e4f e4fVar = this.J0;
        if (e4fVar != null) {
            e4fVar.a();
            this.J0 = null;
        }
        df[] dfVarArr = this.k0;
        df dfVar = dfVarArr[0];
        if (dfVar != null) {
            dfVar.dismiss();
            dfVarArr[0] = null;
        }
        gob gobVar = this.G0;
        if (gobVar != null) {
            gobVar.z(this.H0);
        }
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onInsets(int i, int i2, int i3, int i4) {
        l0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            vb2 vb2Var = this.V;
            if (vb2Var != null) {
                vb2Var.i(fqd.v0(null, fqd.xj, false), fqd.v0(null, fqd.yj, false));
            }
            A0();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    public final void p0(sjb[] sjbVarArr) {
        ljb ljbVar = this.a0;
        if (ljbVar != null) {
            ljbVar.E();
            this.W.setItemAnimator(null);
            this.a0.f();
        }
        this.E0 = false;
        LinearLayout linearLayout = this.e0;
        if (linearLayout == null || linearLayout.getVisibility() != 0) {
            return;
        }
        an.r(this.I0);
        this.e0.animate().alpha(0.0f).setDuration(230L).setListener(new xbb(this, (byte) 2));
        this.W.setVisibility(0);
        this.W.setAlpha(0.0f);
        this.W.animate().alpha(1.0f).setDuration(230L).start();
        for (sjb sjbVar : sjbVarArr) {
            if (sjbVar != null && sjbVar.d == null && sjbVar.f != null) {
                sjbVar.a(this.currentAccount, this.classGuid, this.a.stats_dc, new rr1(this, sjbVar, (byte) 1));
            }
        }
    }

    public final void q0(TLObject tLObject) {
        ArrayList arrayList = new ArrayList();
        byte b = 1;
        if (tLObject instanceof TLRPC.messages_Messages) {
            ArrayList<TLRPC.Message> arrayList2 = ((TLRPC.messages_Messages) tLObject).messages;
            for (int i = 0; i < arrayList2.size(); i++) {
                arrayList.add(new hh7(this.currentAccount, arrayList2.get(i), false, true));
            }
            getMessagesStorage().o1(arrayList2, false, true, true, 0, false, 0, 0L);
        }
        an.h3(new ajb(this, arrayList, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v94 */
    public final void r0(TLObject tLObject) {
        final fkb fkbVar;
        ?? r10;
        String str;
        String str2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str3;
        int i = 10;
        if (tLObject instanceof TL_stats.TL_broadcastStats) {
            TL_stats.TL_broadcastStats tL_broadcastStats = (TL_stats.TL_broadcastStats) tLObject;
            final sjb[] sjbVarArr = {o0(tL_broadcastStats.iv_interactions_graph, oo6.M0(2131748915, "IVInteractionsChartTitle"), 1, false), o0(tL_broadcastStats.followers_graph, oo6.M0(2131750528, "FollowersChartTitle"), 0, false), o0(tL_broadcastStats.top_hours_graph, oo6.M0(2131743481, "TopHoursChartTitle"), 0, false), o0(tL_broadcastStats.interactions_graph, oo6.M0(2131742976, "ViewsAndSharesChartTitle"), 1, false), o0(tL_broadcastStats.growth_graph, oo6.M0(2131749017, "GrowthChartTitle"), 0, false), o0(tL_broadcastStats.views_by_source_graph, oo6.M0(2131742975, "ViewsBySourceChartTitle"), 2, false), o0(tL_broadcastStats.new_followers_by_source_graph, oo6.M0(2131747908, "NewFollowersBySourceChartTitle"), 2, false), o0(tL_broadcastStats.languages_graph, oo6.M0(2131748680, "LanguagesChartTitle"), 4, true), o0(tL_broadcastStats.mute_graph, oo6.M0(2131747485, "NotificationsChartTitle"), 0, false), o0(tL_broadcastStats.reactions_by_emotion_graph, oo6.M0(2131745949, "ReactionsByEmotionChartTitle"), 2, false), o0(tL_broadcastStats.story_interactions_graph, oo6.M0(2131744109, "StoryInteractionsChartTitle"), 1, false), o0(tL_broadcastStats.story_reactions_by_emotion_graph, oo6.M0(2131743954, "StoryReactionsByEmotionChartTitle"), 2, false)};
            sjb sjbVar = sjbVarArr[2];
            if (sjbVar != null) {
                sjbVar.n = true;
            }
            bkb bkbVar = new bkb();
            jqa a = bkb.a(tL_broadcastStats.reactions_per_post);
            str2 = "+";
            bkbVar.o = oo6.M0(2131745942, "ReactionsPerPost");
            bkbVar.p = (String) a.b;
            bkbVar.q = (String) a.e;
            bkbVar.r = ((Boolean) a.c).booleanValue();
            bkbVar.s = ((Boolean) a.d).booleanValue();
            jqa a2 = bkb.a(tL_broadcastStats.reactions_per_story);
            bkbVar.t = oo6.M0(2131745941, "ReactionsPerStory");
            bkbVar.u = (String) a2.b;
            bkbVar.v = (String) a2.e;
            bkbVar.w = ((Boolean) a2.c).booleanValue();
            bkbVar.x = ((Boolean) a2.d).booleanValue();
            jqa a3 = bkb.a(tL_broadcastStats.views_per_story);
            bkbVar.y = oo6.M0(2131742973, "ViewsPerStory");
            bkbVar.z = (String) a3.b;
            bkbVar.A = (String) a3.e;
            bkbVar.B = ((Boolean) a3.c).booleanValue();
            bkbVar.C = ((Boolean) a3.d).booleanValue();
            jqa a4 = bkb.a(tL_broadcastStats.shares_per_story);
            bkbVar.D = oo6.M0(2131744953, "SharesPerStory");
            bkbVar.E = (String) a4.b;
            bkbVar.F = (String) a4.e;
            bkbVar.G = ((Boolean) a4.c).booleanValue();
            bkbVar.H = ((Boolean) a4.d).booleanValue();
            b8c b8cVar = tL_broadcastStats.followers;
            String str4 = "TopHoursChartTitle";
            double d = b8cVar.current;
            double d2 = b8cVar.previous;
            int i2 = (int) (d - d2);
            float abs = d2 == 0.0d ? 0.0f : Math.abs((i2 / ((float) d2)) * 100.0f);
            bkbVar.a = oo6.M0(2131750528, "FollowersChartTitle");
            bkbVar.b = an.p0((int) tL_broadcastStats.followers.current, 0);
            if (i2 == 0 || abs == 0.0f) {
                bkbVar.c = "";
            } else {
                int i3 = (int) abs;
                if (abs == i3) {
                    Locale locale = Locale.ENGLISH;
                    bkbVar.c = ((i2 > 0 ? str2 : "") + an.p0(i2, 0)) + " (" + i3 + "%)";
                } else {
                    bkbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i2 > 0 ? str2 : "") + an.p0(i2, 0), Float.valueOf(abs), "%");
                }
            }
            bkbVar.d = i2 >= 0;
            b8c b8cVar2 = tL_broadcastStats.shares_per_post;
            double d3 = b8cVar2.current;
            double d4 = b8cVar2.previous;
            int i4 = (int) (d3 - d4);
            float abs2 = d4 == 0.0d ? 0.0f : Math.abs((i4 / ((float) d4)) * 100.0f);
            bkbVar.i = oo6.M0(2131744954, "SharesPerPost");
            bkbVar.j = an.p0((int) tL_broadcastStats.shares_per_post.current, 0);
            if (i4 == 0 || abs2 == 0.0f) {
                bkbVar.k = "";
            } else {
                int i5 = (int) abs2;
                if (abs2 == i5) {
                    Locale locale2 = Locale.ENGLISH;
                    bkbVar.k = ((i4 > 0 ? str2 : "") + an.p0(i4, 0)) + " (" + i5 + "%)";
                } else {
                    bkbVar.k = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i4 > 0 ? str2 : "") + an.p0(i4, 0), Float.valueOf(abs2), "%");
                }
            }
            bkbVar.l = i4 >= 0;
            b8c b8cVar3 = tL_broadcastStats.views_per_post;
            double d5 = b8cVar3.current;
            double d6 = b8cVar3.previous;
            int i6 = (int) (d5 - d6);
            float abs3 = d6 == 0.0d ? 0.0f : Math.abs((i6 / ((float) d6)) * 100.0f);
            bkbVar.e = oo6.M0(2131742974, "ViewsPerPost");
            bkbVar.f = an.p0((int) tL_broadcastStats.views_per_post.current, 0);
            if (i6 == 0 || abs3 == 0.0f) {
                bkbVar.g = "";
            } else {
                int i7 = (int) abs3;
                if (abs3 == i7) {
                    Locale locale3 = Locale.ENGLISH;
                    bkbVar.g = ((i6 > 0 ? str2 : "") + an.p0(i6, 0)) + " (" + i7 + "%)";
                } else {
                    bkbVar.g = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i6 > 0 ? str2 : "") + an.p0(i6, 0), Float.valueOf(abs3), "%");
                }
            }
            bkbVar.h = i6 >= 0;
            d8c d8cVar = tL_broadcastStats.enabled_notifications;
            float f = (float) ((d8cVar.part / d8cVar.total) * 100.0d);
            bkbVar.m = oo6.M0(2131751066, "EnabledNotifications");
            int i8 = (int) f;
            if (f == i8) {
                Locale locale4 = Locale.ENGLISH;
                bkbVar.n = wr1.o(i8, "%");
            } else {
                bkbVar.n = String.format(Locale.ENGLISH, "%.2f%s", Float.valueOf(f), "%");
            }
            fkbVar = this;
            fkbVar.f = bkbVar;
            c8c c8cVar = tL_broadcastStats.period;
            fkbVar.i0 = c8cVar.max_date * 1000;
            fkbVar.j0 = c8cVar.min_date * 1000;
            ArrayList arrayList3 = fkbVar.y0;
            arrayList3.clear();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<s5c> arrayList5 = tL_broadcastStats.recent_posts_interactions;
            int size = arrayList5.size();
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                s5c s5cVar = arrayList5.get(i11);
                int i12 = i11 + 1;
                ArrayList<s5c> arrayList6 = arrayList5;
                s5c s5cVar2 = s5cVar;
                int i13 = size;
                dkb dkbVar = new dkb();
                dkbVar.a = s5cVar2;
                if (s5cVar2 instanceof t5c) {
                    arrayList3.add(dkbVar);
                    str3 = str4;
                    fkbVar.w0.put(dkbVar.b(), i9);
                    i9++;
                } else {
                    str3 = str4;
                }
                if (s5cVar2 instanceof u5c) {
                    arrayList4.add(Integer.valueOf(dkbVar.b()));
                    fkbVar.A0.add(dkbVar);
                    fkbVar.x0.put(dkbVar.b(), i10);
                    i10++;
                }
                size = i13;
                arrayList5 = arrayList6;
                i11 = i12;
                str4 = str3;
            }
            str = str4;
            an.h3(new ajb(fkbVar, arrayList4, (byte) 0));
            if (arrayList3.size() > 0) {
                int b = ((dkb) arrayList3.get(0)).b();
                int size2 = arrayList3.size();
                ms7 messagesStorage = fkbVar.getMessagesStorage();
                long j = -fkbVar.b;
                int i14 = fkbVar.classGuid;
                messagesStorage.getClass();
                messagesStorage.a.b(new wq7(messagesStorage, hvd.d(null, "MessagesStorage.getMessages: storageQueue.postRunnable"), null, j, 0L, size2, b, 0, 0, i14, 0, 0, 0L, 0, true, false));
            }
            r10 = 0;
            final Object[] objArr = 0 == true ? 1 : 0;
            an.h3(new Runnable(fkbVar) { // from class: bjb
                public final /* synthetic */ fkb b;

                {
                    this.b = fkbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b2 = objArr;
                    sjb[] sjbVarArr2 = sjbVarArr;
                    fkb fkbVar2 = this.b;
                    fkbVar2.getClass();
                    switch (b2) {
                        case 0:
                            fkbVar2.r = sjbVarArr2[0];
                            fkbVar2.h = sjbVarArr2[1];
                            fkbVar2.e = sjbVarArr2[2];
                            fkbVar2.n = sjbVarArr2[3];
                            fkbVar2.d = sjbVarArr2[4];
                            fkbVar2.s = sjbVarArr2[5];
                            fkbVar2.w = sjbVarArr2[6];
                            fkbVar2.x = sjbVarArr2[7];
                            fkbVar2.y = sjbVarArr2[8];
                            fkbVar2.H = sjbVarArr2[9];
                            fkbVar2.I = sjbVarArr2[10];
                            fkbVar2.J = sjbVarArr2[11];
                            fkbVar2.p0(sjbVarArr2);
                            break;
                        default:
                            fkbVar2.d = sjbVarArr2[0];
                            fkbVar2.L = sjbVarArr2[1];
                            fkbVar2.M = sjbVarArr2[2];
                            fkbVar2.N = sjbVarArr2[3];
                            fkbVar2.O = sjbVarArr2[4];
                            fkbVar2.P = sjbVarArr2[5];
                            fkbVar2.e = sjbVarArr2[6];
                            fkbVar2.Q = sjbVarArr2[7];
                            fkbVar2.p0(sjbVarArr2);
                            break;
                    }
                }
            });
        } else {
            fkbVar = this;
            r10 = 0;
            str = "TopHoursChartTitle";
            str2 = "+";
        }
        if (tLObject instanceof ioc) {
            ioc iocVar = (ioc) tLObject;
            sjb o0 = o0(iocVar.growth_graph, oo6.M0(2131749017, "GrowthChartTitle"), r10, r10);
            sjb o02 = o0(iocVar.members_graph, oo6.M0(2131749069, "GroupMembersChartTitle"), r10, r10);
            sjb o03 = o0(iocVar.new_members_by_source_graph, oo6.M0(2131747905, "NewMembersBySourceChartTitle"), 2, r10);
            sjb o04 = o0(iocVar.languages_graph, oo6.M0(2131748257, "MembersLanguageChartTitle"), 4, true);
            sjb o05 = o0(iocVar.messages_graph, oo6.M0(2131748096, "MessagesChartTitle"), 2, r10);
            sjb o06 = o0(iocVar.actions_graph, oo6.M0(2131754482, "ActionsChartTitle"), 1, r10);
            sjb o07 = o0(iocVar.top_hours_graph, oo6.M0(2131743481, str), r10, r10);
            sjb o08 = o0(iocVar.weekdays_graph, oo6.M0(2131743482, "TopDaysOfWeekChartTitle"), 4, r10);
            final sjb[] sjbVarArr2 = new sjb[8];
            sjbVarArr2[r10] = o0;
            sjbVarArr2[1] = o02;
            sjbVarArr2[2] = o03;
            sjbVarArr2[3] = o04;
            sjbVarArr2[4] = o05;
            sjbVarArr2[5] = o06;
            sjbVarArr2[6] = o07;
            sjbVarArr2[7] = o08;
            sjb sjbVar2 = sjbVarArr2[6];
            if (sjbVar2 != null) {
                sjbVar2.n = true;
            }
            sjb sjbVar3 = sjbVarArr2[7];
            if (sjbVar3 != null) {
                sjbVar3.o = true;
            }
            ckb ckbVar = new ckb();
            b8c b8cVar4 = iocVar.members;
            double d7 = b8cVar4.current;
            double d8 = b8cVar4.previous;
            int i15 = (int) (d7 - d8);
            float abs4 = d8 == 0.0d ? 0.0f : Math.abs((i15 / ((float) d8)) * 100.0f);
            ckbVar.a = oo6.M0(2131748256, "MembersOverviewTitle");
            ckbVar.b = an.p0((int) iocVar.members.current, 0);
            if (i15 == 0 || abs4 == 0.0f) {
                ckbVar.c = "";
            } else {
                int i16 = (int) abs4;
                if (abs4 == i16) {
                    Locale locale5 = Locale.ENGLISH;
                    ckbVar.c = ((i15 > 0 ? str2 : "") + an.p0(i15, 0)) + " (" + i16 + "%)";
                } else {
                    ckbVar.c = String.format(Locale.ENGLISH, "%s (%.1f%s)", (i15 > 0 ? str2 : "") + an.p0(i15, 0), Float.valueOf(abs4), "%");
                }
            }
            ckbVar.d = i15 >= 0;
            b8c b8cVar5 = iocVar.viewers;
            double d9 = b8cVar5.current;
            double d10 = b8cVar5.previous;
            int i17 = (int) (d9 - d10);
            float abs5 = d10 == 0.0d ? 0.0f : Math.abs((i17 / ((float) d10)) * 100.0f);
            ckbVar.i = oo6.M0(2131742978, "ViewingMembers");
            ckbVar.j = an.p0((int) iocVar.viewers.current, 0);
            if (i17 == 0 || abs5 == 0.0f) {
                ckbVar.k = "";
            } else {
                Locale locale6 = Locale.ENGLISH;
                ckbVar.k = (i17 > 0 ? str2 : "") + an.p0(i17, 0);
            }
            ckbVar.l = i17 >= 0;
            b8c b8cVar6 = iocVar.posters;
            double d11 = b8cVar6.current;
            double d12 = b8cVar6.previous;
            int i18 = (int) (d11 - d12);
            float abs6 = d12 == 0.0d ? 0.0f : Math.abs((i18 / ((float) d12)) * 100.0f);
            ckbVar.m = oo6.M0(2131746633, "PostingMembers");
            ckbVar.n = an.p0((int) iocVar.posters.current, 0);
            if (i18 == 0 || abs6 == 0.0f) {
                ckbVar.o = "";
            } else {
                Locale locale7 = Locale.ENGLISH;
                ckbVar.o = (i18 > 0 ? str2 : "") + an.p0(i18, 0);
            }
            ckbVar.p = i18 >= 0;
            b8c b8cVar7 = iocVar.messages;
            double d13 = b8cVar7.current;
            double d14 = b8cVar7.previous;
            int i19 = (int) (d13 - d14);
            float abs7 = d14 == 0.0d ? 0.0f : Math.abs((i19 / ((float) d14)) * 100.0f);
            ckbVar.e = oo6.M0(2131748087, "MessagesOverview");
            ckbVar.f = an.p0((int) iocVar.messages.current, 0);
            if (i19 == 0 || abs7 == 0.0f) {
                ckbVar.g = "";
            } else {
                Locale locale8 = Locale.ENGLISH;
                ckbVar.g = (i19 > 0 ? str2 : "") + an.p0(i19, 0);
            }
            ckbVar.h = i19 >= 0;
            fkbVar.K = ckbVar;
            c8c c8cVar2 = iocVar.period;
            fkbVar.i0 = c8cVar2.max_date * 1000;
            fkbVar.j0 = c8cVar2.min_date * 1000;
            ArrayList<TL_stats.TL_statsGroupTopPoster> arrayList7 = iocVar.top_posters;
            if (arrayList7 != null && !arrayList7.isEmpty()) {
                int i20 = 0;
                while (true) {
                    int size3 = iocVar.top_posters.size();
                    arrayList = fkbVar.R;
                    arrayList2 = fkbVar.S;
                    if (i20 >= size3) {
                        break;
                    }
                    TL_stats.TL_statsGroupTopPoster tL_statsGroupTopPoster = iocVar.top_posters.get(i20);
                    ArrayList<TLRPC.User> arrayList8 = iocVar.users;
                    zjb zjbVar = new zjb();
                    zjbVar.a = zjb.a(arrayList8, tL_statsGroupTopPoster.user_id);
                    StringBuilder sb = new StringBuilder();
                    int i21 = tL_statsGroupTopPoster.messages;
                    if (i21 > 0) {
                        sb.append(oo6.G(i21, "messages", new Object[0]));
                    }
                    if (tL_statsGroupTopPoster.avg_chars > 0) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(oo6.a0("CharactersPerMessage", null, 2131752178, oo6.G(tL_statsGroupTopPoster.avg_chars, "Characters", new Object[0])));
                    }
                    zjbVar.b = sb.toString();
                    int i22 = i;
                    if (arrayList2.size() < i22) {
                        arrayList2.add(zjbVar);
                    }
                    arrayList.add(zjbVar);
                    i20++;
                    i = i22;
                }
                if (arrayList.size() - arrayList2.size() < 2) {
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopAdmin> arrayList9 = iocVar.top_admins;
            if (arrayList9 != null && !arrayList9.isEmpty()) {
                for (int i23 = 0; i23 < iocVar.top_admins.size(); i23++) {
                    TL_stats.TL_statsGroupTopAdmin tL_statsGroupTopAdmin = iocVar.top_admins.get(i23);
                    ArrayList<TLRPC.User> arrayList10 = iocVar.users;
                    zjb zjbVar2 = new zjb();
                    zjbVar2.a = zjb.a(arrayList10, tL_statsGroupTopAdmin.user_id);
                    StringBuilder sb2 = new StringBuilder();
                    int i24 = tL_statsGroupTopAdmin.deleted;
                    if (i24 > 0) {
                        sb2.append(oo6.G(i24, "Deletions", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.banned > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(oo6.G(tL_statsGroupTopAdmin.banned, "Bans", new Object[0]));
                    }
                    if (tL_statsGroupTopAdmin.kicked > 0) {
                        if (sb2.length() > 0) {
                            sb2.append(", ");
                        }
                        sb2.append(oo6.G(tL_statsGroupTopAdmin.kicked, "Restrictions", new Object[0]));
                    }
                    zjbVar2.b = sb2.toString();
                    fkbVar.U.add(zjbVar2);
                }
            }
            ArrayList<TL_stats.TL_statsGroupTopInviter> arrayList11 = iocVar.top_inviters;
            if (arrayList11 != null && !arrayList11.isEmpty()) {
                for (int i25 = 0; i25 < iocVar.top_inviters.size(); i25++) {
                    TL_stats.TL_statsGroupTopInviter tL_statsGroupTopInviter = iocVar.top_inviters.get(i25);
                    ArrayList<TLRPC.User> arrayList12 = iocVar.users;
                    zjb zjbVar3 = new zjb();
                    zjbVar3.a = zjb.a(arrayList12, tL_statsGroupTopInviter.user_id);
                    int i26 = tL_statsGroupTopInviter.invitations;
                    if (i26 > 0) {
                        zjbVar3.b = oo6.G(i26, "Invitations", new Object[0]);
                    } else {
                        zjbVar3.b = "";
                    }
                    fkbVar.T.add(zjbVar3);
                }
            }
            final byte b2 = 1;
            an.h3(new Runnable(fkbVar) { // from class: bjb
                public final /* synthetic */ fkb b;

                {
                    this.b = fkbVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b2;
                    sjb[] sjbVarArr22 = sjbVarArr2;
                    fkb fkbVar2 = this.b;
                    fkbVar2.getClass();
                    switch (b22) {
                        case 0:
                            fkbVar2.r = sjbVarArr22[0];
                            fkbVar2.h = sjbVarArr22[1];
                            fkbVar2.e = sjbVarArr22[2];
                            fkbVar2.n = sjbVarArr22[3];
                            fkbVar2.d = sjbVarArr22[4];
                            fkbVar2.s = sjbVarArr22[5];
                            fkbVar2.w = sjbVarArr22[6];
                            fkbVar2.x = sjbVarArr22[7];
                            fkbVar2.y = sjbVarArr22[8];
                            fkbVar2.H = sjbVarArr22[9];
                            fkbVar2.I = sjbVarArr22[10];
                            fkbVar2.J = sjbVarArr22[11];
                            fkbVar2.p0(sjbVarArr22);
                            break;
                        default:
                            fkbVar2.d = sjbVarArr22[0];
                            fkbVar2.L = sjbVarArr22[1];
                            fkbVar2.M = sjbVarArr22[2];
                            fkbVar2.N = sjbVarArr22[3];
                            fkbVar2.O = sjbVarArr22[4];
                            fkbVar2.P = sjbVarArr22[5];
                            fkbVar2.e = sjbVarArr22[6];
                            fkbVar2.Q = sjbVarArr22[7];
                            fkbVar2.p0(sjbVarArr22);
                            break;
                    }
                }
            });
        }
    }

    public final void s0() {
        mxc mxcVar = new mxc();
        mxcVar.id = new ArrayList<>();
        ArrayList arrayList = this.y0;
        int size = arrayList.size();
        byte b = 0;
        int i = 0;
        for (int i2 = this.w0.get(this.v0); i2 < size; i2++) {
            if (((dkb) arrayList.get(i2)).b == null) {
                mxcVar.id.add(wp7.l1(((dkb) arrayList.get(i2)).b()));
                i++;
                if (i > 50) {
                    break;
                }
            }
        }
        mxcVar.channel = wp7.w1(this.currentAccount).j1(this.b);
        this.D0 = true;
        getConnectionsManager().sendRequest(mxcVar, new zib(this, b));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t0() {
        agd agdVar;
        if (this.r0) {
            return;
        }
        boolean z = this.f0;
        long j = this.b;
        if (z) {
            bgd bgdVar = new bgd();
            bgdVar.channel = wp7.w1(this.currentAccount).j1(j);
            agdVar = bgdVar;
        } else {
            agd agdVar2 = new agd();
            agdVar2.channel = wp7.w1(this.currentAccount).j1(j);
            agdVar = agdVar2;
        }
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(agdVar, new zib(this, (byte) 1), null, null, 0, this.a.stats_dc, 1, true), this.classGuid);
    }

    public final void u0() {
        ArrayList arrayList = this.B0;
        arrayList.clear();
        ArrayList arrayList2 = this.A0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            dkb dkbVar = (dkb) obj;
            hh7 f = this.G0.f(dkbVar.b());
            if (f != null) {
                dkbVar.b = f;
                arrayList.add(dkbVar);
            }
        }
        this.x0.clear();
        arrayList2.clear();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void w0(View view) {
        if (view instanceof rjb) {
            return;
        }
        if (!(view instanceof iua) || this.W.h1()) {
            if (view instanceof pn1) {
                ((pn1) view).a();
                return;
            }
            return;
        }
        Drawable background = view.getBackground();
        if (background instanceof jr2) {
            jr2 jr2Var = (jr2) background;
            if ((jr2Var.a instanceof ColorDrawable) && jr2Var.b != null) {
                int v0 = fqd.v0(null, fqd.V6, false);
                if (this.K0 == null || this.L0 != v0) {
                    this.L0 = v0;
                    this.K0 = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                ((ColorDrawable) jr2Var.a).setColor(fqd.v0(null, fqd.U6, false));
                jr2Var.b.setColorFilter(this.K0);
                view.invalidate();
                return;
            }
        }
        jr2 jr2Var2 = new jr2(new ColorDrawable(fqd.v0(null, fqd.U6, false)), fqd.Y0(org.telegram.messenger.a.b, R.drawable.greydivider, fqd.V6), 0, 0);
        jr2Var2.x = true;
        view.setBackground(jr2Var2);
    }

    public final void x0(int i, boolean z) {
        int i2 = 0;
        while (true) {
            hb5[] hb5VarArr = this.u0;
            if (i2 >= hb5VarArr.length) {
                return;
            }
            hb5VarArr[i2].f(i2 == i, z);
            i2++;
        }
    }

    public final void y0(boolean z, float f) {
        for (int i = 0; i < this.u0.length; i++) {
            float max = Math.max(0.0f, 1.0f - Math.abs(i - f));
            hb5 hb5Var = this.u0[i];
            hb5Var.N = max;
            hb5Var.M = z;
            hb5Var.invalidate();
        }
        this.s0.invalidate();
    }

    public final void z0() {
        ArrayList arrayList = this.C0;
        arrayList.clear();
        arrayList.addAll(this.z0);
        arrayList.addAll(this.B0);
        Collections.sort(arrayList, Collections.reverseOrder(Comparator$-CC.comparingLong(new zi((byte) 4))));
    }
}
