package org.telegram.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class WallpapersListActivity extends org.telegram.ui.ActionBar.e implements nu7 {
    public static final int[][] h0 = {new int[]{-2368069, -9722489, -2762611, -7817084}, new int[]{-7487253, -4599318, -3755537, -1320977}, new int[]{-6832405, -5117462, -3755537, -1067044}, new int[]{-7676942, -7827988, -1859606, -9986835}, new int[]{-5190165, -6311702, -4461867, -5053475}, new int[]{-2430264, -6114049, -1258497, -4594945}, new int[]{-2298990, -7347754, -9985038, -8006011}, new int[]{-1399954, -990074, -876865, -1523602}, new int[]{-15438, -1916673, -6222, -471346}, new int[]{-2891798}, new int[]{-5913125}, new int[]{-9463352}, new int[]{-2956375}, new int[]{-5974898}, new int[]{-8537234}, new int[]{-1647186}, new int[]{-2769263}, new int[]{-3431303}, new int[]{-1326919}, new int[]{-2054243}, new int[]{-3573648}, new int[]{-1328696}, new int[]{-2056777}, new int[]{-2984557}, new int[]{-2440467}, new int[]{-2906649}, new int[]{-4880430}, new int[]{-4013331}, new int[]{-5921305}, new int[]{-8421424}, new int[]{-4005139}, new int[]{-5908761}, new int[]{-8406320}, new int[]{-2702663}, new int[]{-6518654}, new int[]{-16777216}};
    public static final int[][] i0 = {new int[]{-14797481, -15394250, -14924974, -14006975}, new int[]{-14867905, -14870478, -14997181, -15460815}, new int[]{-14666695, -15720408, -14861254, -15260107}, new int[]{-14932175, -15066075, -14208965, -15000799}, new int[]{-12968902, -14411460, -13029826, -15067598}, new int[]{-13885157, -12307670, -14542561, -12899018}, new int[]{-14797481, -15196106, -14924974, -15325638}, new int[]{-15658442, -15449521, -16047308, -12897955}, new int[]{-13809610, -15258855, -13221071, -15715791}, new int[]{-14865092}, new int[]{-15656154}, new int[]{-16051170}, new int[]{-14731745}, new int[]{-15524075}, new int[]{-15853808}, new int[]{-13685209}, new int[]{-14014945}, new int[]{-15132649}, new int[]{-12374480}, new int[]{-13755362}, new int[]{-14740716}, new int[]{-12374468}, new int[]{-13755352}, new int[]{-14740709}, new int[]{-12833213}, new int[]{-14083026}, new int[]{-14872031}, new int[]{-13554109}, new int[]{-14803922}, new int[]{-15461855}, new int[]{-13680833}, new int[]{-14602960}, new int[]{-15458784}, new int[]{-14211804}, new int[]{-15132906}, new int[]{-16777216}};
    public static final int[] j0 = {-16746753, -65536, -30208, -13824, -16718798, -14702165, -9240406, -409915, -9224159, -16777216, -10725281, -1};
    public static final String[] k0 = {"Blue", "Red", "Orange", "Yellow", "Green", "Teal", "Purple", "Pink", "Brown", "Black", "Gray", "White"};
    public static final int[] l0 = {2131753662, 2131746001, 2131747426, 2131742323, 2131749233, 2131743825, 2131746234, 2131746892, 2131752854, 2131753683, 2131749234, 2131742360};
    public w4d E;
    public x4d F;
    public ye9 G;
    public y4d H;
    public z4d I;
    public xs J;
    public xta K;
    public l54 L;
    public ce M;
    public ao2 N;
    public byte O;
    public String P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public boolean W;
    public boolean X;
    public final ArrayList Y;
    public final HashMap Z;
    public int a;
    public final HashMap a0;
    public int b;
    public final ArrayList b0;
    public int c;
    public final ArrayList c0;
    public int d;
    public ArrayList d0;
    public int e;
    public final HashMap e0;
    public int f;
    public final LongSparseArray f0;
    public boolean g0;
    public int h;
    public int n;
    public final boolean r;
    public Paint s;
    private int uploadImageRow;
    public Paint w;
    public w4d x;
    public x4d y;

    /* JADX WARN: Multi-variable type inference failed */
    public WallpapersListActivity(int i) {
        super(null);
        this.O = (byte) 3;
        this.P = "";
        this.Y = new ArrayList();
        this.Z = new HashMap();
        this.a0 = new HashMap();
        this.b0 = new ArrayList();
        this.c0 = new ArrayList();
        this.d0 = new ArrayList();
        this.e0 = new HashMap();
        this.f0 = new LongSparseArray();
        this.r = i;
    }

    public static void B0(ArrayList arrayList, boolean z) {
        for (int[] iArr : z ? i0 : h0) {
            if (iArr.length == 1) {
                arrayList.add(new w4d(iArr[0], 0, 45, "c"));
            } else {
                arrayList.add(new w4d(iArr[0], iArr[1], iArr[2], iArr[3], "c"));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [org.telegram.tgnet.TLRPC$TL_wallPaper, org.telegram.tgnet.TLRPC$WallPaper] */
    /* JADX WARN: Type inference failed for: r5v15, types: [w4d] */
    public final void C0() {
        HashMap hashMap;
        TLRPC.TL_wallPaper tL_wallPaper;
        final String str;
        final long j;
        Object obj;
        TLRPC.TL_wallPaper tL_wallPaper2;
        TLRPC.WallPaper wallPaper;
        w4d w4dVar;
        int i;
        int i2;
        w4d w4dVar2;
        int i3;
        int i4;
        String str2;
        TLRPC.TL_wallPaper tL_wallPaper3;
        Object obj2;
        ?? r0 = this.r;
        if (r0 == 0 || r0 == 2) {
            li7.e1();
            w4d w4dVar3 = this.x;
            ArrayList arrayList = this.b0;
            if (w4dVar3 != null) {
                arrayList.remove(w4dVar3);
                this.x = null;
            }
            x4d x4dVar = this.y;
            if (x4dVar != null) {
                arrayList.remove(x4dVar);
                this.y = null;
            }
            w4d w4dVar4 = this.E;
            if (w4dVar4 == null) {
                w4d w4dVar5 = new w4d(-2368069, -9722489, -2762611, -7817084, "d");
                this.E = w4dVar5;
                w4dVar5.h = 0.34f;
            } else {
                arrayList.remove(w4dVar4);
            }
            x4d x4dVar2 = this.F;
            if (x4dVar2 != null) {
                arrayList.remove(x4dVar2);
            }
            int size = arrayList.size();
            int i5 = 0;
            while (true) {
                hashMap = this.Z;
                if (i5 >= size) {
                    tL_wallPaper = 0;
                    break;
                }
                Object obj3 = arrayList.get(i5);
                if (obj3 instanceof w4d) {
                    tL_wallPaper = (w4d) obj3;
                    String str3 = tL_wallPaper.a;
                    if (str3 != null) {
                        tL_wallPaper.g = (TLRPC.TL_wallPaper) hashMap.get(str3);
                    }
                    if (!"c".equals(tL_wallPaper.a)) {
                        String str4 = tL_wallPaper.a;
                        if (str4 != null && !TextUtils.equals(this.P, str4)) {
                            i5++;
                        }
                    }
                    if (this.Q == tL_wallPaper.b) {
                        int i6 = this.R;
                        if (i6 != tL_wallPaper.c) {
                            continue;
                        } else if (this.S != tL_wallPaper.d) {
                            continue;
                        } else if (this.T != tL_wallPaper.e) {
                            continue;
                        } else if (i6 == 0 || this.U == tL_wallPaper.f) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                } else {
                    if (obj3 instanceof TLRPC.TL_wallPaper) {
                        tL_wallPaper = (TLRPC.TL_wallPaper) obj3;
                        if (tL_wallPaper.settings != null && TextUtils.equals(this.P, tL_wallPaper.slug) && this.Q == jwb.Z0(tL_wallPaper.settings.background_color) && this.R == jwb.Z0(tL_wallPaper.settings.second_background_color) && this.S == jwb.Z0(tL_wallPaper.settings.third_background_color) && this.T == jwb.Z0(tL_wallPaper.settings.fourth_background_color) && ((this.R == 0 || this.U == am.t1(tL_wallPaper.settings.rotation, false)) && Math.abs(jwb.T0(tL_wallPaper.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
                            break;
                        }
                    } else {
                        continue;
                    }
                    i5++;
                }
            }
            if (tL_wallPaper instanceof TLRPC.WallPaper) {
                TLRPC.TL_wallPaper tL_wallPaper4 = tL_wallPaper;
                dwb dwbVar = jwb.I.j0;
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper4.settings;
                if (wallPaperSettings != null && this.Q == jwb.Z0(wallPaperSettings.background_color) && this.R == jwb.Z0(tL_wallPaper4.settings.second_background_color) && this.S == jwb.Z0(tL_wallPaper4.settings.third_background_color) && this.T == jwb.Z0(tL_wallPaper4.settings.fourth_background_color) && (this.R == 0 || this.S != 0 || this.U == am.t1(tL_wallPaper4.settings.rotation, false) || Math.abs(jwb.T0(tL_wallPaper4.settings.intensity / 100.0f) - this.V) <= 0.001f)) {
                    str2 = this.P;
                    tL_wallPaper3 = null;
                    obj2 = tL_wallPaper;
                } else {
                    str2 = "";
                    tL_wallPaper3 = tL_wallPaper4;
                    obj2 = null;
                }
                str = str2;
                tL_wallPaper2 = tL_wallPaper3;
                obj = obj2;
                j = tL_wallPaper4.id;
            } else {
                str = this.P;
                j = (!(tL_wallPaper instanceof w4d) || (wallPaper = tL_wallPaper.k) == null) ? 0L : wallPaper.id;
                obj = tL_wallPaper;
                tL_wallPaper2 = null;
            }
            final boolean o = jwb.C0().o();
            try {
                Collections.sort(arrayList, new Comparator() { // from class: q4d
                    /* JADX WARN: Code restructure failed: missing block: B:41:0x0072, code lost:
                    
                        if (r7 == false) goto L36;
                     */
                    @Override // java.util.Comparator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final int compare(Object obj4, Object obj5) {
                        ArrayList arrayList2 = WallpapersListActivity.this.Y;
                        if (obj4 instanceof w4d) {
                            obj4 = ((w4d) obj4).k;
                        }
                        if (obj5 instanceof w4d) {
                            obj5 = ((w4d) obj5).k;
                        }
                        if (!(obj4 instanceof TLRPC.WallPaper) || !(obj5 instanceof TLRPC.WallPaper)) {
                            return 0;
                        }
                        TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) obj4;
                        TLRPC.WallPaper wallPaper3 = (TLRPC.WallPaper) obj5;
                        long j2 = j;
                        if (j2 == 0) {
                            String str5 = wallPaper2.slug;
                            String str6 = str;
                            if (str6.equals(str5)) {
                                return -1;
                            }
                            if (str6.equals(wallPaper3.slug)) {
                                return 1;
                            }
                        } else {
                            if (wallPaper2.id == j2) {
                                return -1;
                            }
                            if (wallPaper3.id == j2) {
                                return 1;
                            }
                        }
                        boolean z = o;
                        if (!z) {
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wallPaper2.slug)) {
                                return -1;
                            }
                            if ("qeZWES8rGVIEAAAARfWlK1lnfiI".equals(wallPaper3.slug)) {
                                return 1;
                            }
                        }
                        int indexOf = arrayList2.indexOf(wallPaper2);
                        int indexOf2 = arrayList2.indexOf(wallPaper3);
                        boolean z2 = wallPaper2.dark;
                        boolean z3 = wallPaper3.dark;
                        if (z2) {
                            if (!z3) {
                                if (!z3) {
                                    return z ? -1 : 1;
                                }
                                return z ? 1 : -1;
                            }
                            if (indexOf <= indexOf2) {
                                return indexOf < indexOf2 ? -1 : 0;
                            }
                            return 1;
                        }
                    }
                });
            } catch (Exception e) {
                lf4.g(e, true);
            }
            if (jwb.g1() && TextUtils.isEmpty(jwb.g0)) {
                x4d x4dVar3 = this.F;
                if (x4dVar3 == null) {
                    x4dVar3 = new x4d();
                    x4dVar3.a = "t";
                    x4dVar3.b = -2;
                    x4dVar3.c = -2;
                    this.F = x4dVar3;
                }
                arrayList.add(0, x4dVar3);
            } else {
                this.F = null;
            }
            iwb iwbVar = jwb.I;
            if (TextUtils.isEmpty(this.P) || (!"d".equals(this.P) && obj == null)) {
                if ("c".equals(this.P) || (i2 = this.Q) == 0) {
                    int i7 = this.Q;
                    if (i7 != 0) {
                        int i8 = this.R;
                        if (i8 == 0 || (i = this.S) == 0) {
                            w4dVar = new w4d(i7, i8, this.U, this.P);
                            this.x = w4dVar;
                        } else {
                            w4dVar = new w4d(i7, i8, i, this.T, this.P);
                            this.x = w4dVar;
                            w4dVar.f = this.U;
                        }
                        arrayList.add(0, w4dVar);
                    } else if (iwbVar.j0 != null && !hashMap.containsKey(this.P)) {
                        x4d x4dVar4 = new x4d(a4d.e(iwbVar.j0.a), a4d.e(iwbVar.j0.b), this.P);
                        this.y = x4dVar4;
                        arrayList.add(this.F != null ? 1 : 0, x4dVar4);
                    }
                } else if (iwbVar.j0 != null) {
                    w4d w4dVar6 = new w4d(this.P, i2, this.R, this.S, this.T, this.U, this.V, this.W);
                    this.x = w4dVar6;
                    w4dVar6.g = tL_wallPaper2;
                    arrayList.add(0, w4dVar6);
                }
            } else if (obj == null && this.Q != 0 && "c".equals(this.P)) {
                int i9 = this.R;
                if (i9 == 0 || (i3 = this.S) == 0 || (i4 = this.T) == 0) {
                    w4dVar2 = new w4d(this.Q, i9, this.U, this.P);
                    this.x = w4dVar2;
                } else {
                    w4dVar2 = new w4d(this.Q, i9, i3, i4, this.P);
                    this.x = w4dVar2;
                    w4dVar2.f = this.U;
                }
                arrayList.add(0, w4dVar2);
            }
            if ("d".equals(this.P) || arrayList.isEmpty()) {
                arrayList.add(0, this.E);
            } else {
                arrayList.add(1, this.E);
            }
            I0();
        }
    }

    public final void D0() {
        if (this.simpleActionBar.M()) {
            this.f0.clear();
            this.simpleActionBar.L();
            J0();
        }
        ce ceVar = new ce(3, null, getParentActivity());
        this.M = ceVar;
        ceVar.j0 = false;
        ceVar.show();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TL_account.resetWallPapers(), new lu9(this, (byte) 26));
    }

    public final void E0(int i) {
        if (getParentActivity() == null || this.G.getAdapter() == this.I) {
            return;
        }
        if (i == this.uploadImageRow) {
            this.N.C();
            return;
        }
        if (i == this.b) {
            WallpapersListActivity wallpapersListActivity = new WallpapersListActivity(1);
            wallpapersListActivity.d0 = this.d0;
            presentFragment(wallpapersListActivity);
        } else if (i == this.e) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            String M0 = jh6.M0(2131745761, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131745762, null);
            alertDialog$Builder.j(jh6.M0(2131745773, null), new r4d(this));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            showDialog(ceVar);
            TextView textView = (TextView) ceVar.d(-1);
            if (textView != null) {
                hxb.X(textView, jwb.q7, null);
            }
        }
    }

    public final void F0(boolean z) {
        long j = 0;
        if (!z) {
            ArrayList arrayList = this.Y;
            int size = arrayList.size();
            long j2 = 0;
            for (int i = 0; i < size; i++) {
                Object obj = arrayList.get(i);
                if (obj instanceof TLRPC.WallPaper) {
                    long j3 = ((TLRPC.WallPaper) obj).id;
                    if (j3 >= 0) {
                        j2 = rx6.r(j2, j3);
                    }
                }
            }
            j = j2;
        }
        TL_account.getWallPapers getwallpapers = new TL_account.getWallPapers();
        getwallpapers.hash = j;
        ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(getwallpapers, new ca1((byte) 13, this, z)), this.classGuid);
    }

    public final void G0(y32 y32Var, Object obj, int i) {
        Object obj2 = obj;
        boolean z = true;
        if (this.simpleActionBar.M()) {
            Object obj3 = obj2 instanceof w4d ? ((w4d) obj2).k : obj2;
            if (obj3 instanceof TLRPC.WallPaper) {
                TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) obj3;
                long j = wallPaper.id;
                LongSparseArray longSparseArray = this.f0;
                int indexOfKey = longSparseArray.indexOfKey(j);
                long j2 = wallPaper.id;
                if (indexOfKey >= 0) {
                    longSparseArray.remove(j2);
                } else {
                    longSparseArray.put(j2, obj2);
                }
                int size = longSparseArray.size();
                qta qtaVar = this.simpleActionBar;
                if (size == 0) {
                    qtaVar.L();
                } else {
                    qtaVar.Z(longSparseArray.size(), true);
                }
                this.g0 = false;
                y32Var.c(i, longSparseArray.indexOfKey(wallPaper.id) >= 0, true);
                return;
            }
            return;
        }
        boolean z2 = obj2 instanceof TLRPC.TL_wallPaper;
        Bitmap bitmap = null;
        String str = z2 ? ((TLRPC.TL_wallPaper) obj2).slug : obj2 instanceof w4d ? ((w4d) obj2).a : obj2 instanceof x4d ? ((x4d) obj2).a : null;
        if (z2) {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj2;
            if (tL_wallPaper.pattern) {
                String str2 = tL_wallPaper.slug;
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                w4d w4dVar = new w4d(str2, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, am.t1(wallPaperSettings.rotation, false), r1.intensity / 100.0f, tL_wallPaper.settings.motion);
                w4dVar.g = tL_wallPaper;
                w4dVar.k = tL_wallPaper;
                obj2 = w4dVar;
            }
        }
        cg2 cg2Var = new cg2(obj2, bitmap, z, (byte) 4);
        if (this.r) {
            cg2Var.K1 = new r4d(this);
        }
        if (this.P.equals(str)) {
            boolean z3 = this.X;
            boolean z4 = this.W;
            float f = this.V;
            cg2Var.H1 = z3;
            cg2Var.G1 = z4;
            cg2Var.p1 = f;
        }
        cg2Var.W0 = this.d0;
        if (cg2Var.b == 1 || (cg2Var.D1 instanceof w4d)) {
            ((w4d) cg2Var.D1).getClass();
        }
        cg2Var.i1(0L);
        kh0 kh0Var = new kh0();
        kh0Var.a = true;
        cg2Var.a.a = this.resourceProvider;
        kh0Var.c = new fta((byte) 23);
        kh0Var.e = true;
        showAsSheet(cg2Var, kh0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean H0(y32 y32Var, Object obj, int i) {
        boolean z = this.r;
        if (z != 2 && z != 3) {
            Object obj2 = obj instanceof w4d ? ((w4d) obj).k : obj;
            if (!this.simpleActionBar.M() && getParentActivity() != null && (obj2 instanceof TLRPC.WallPaper)) {
                am.w1(getParentActivity().getCurrentFocus());
                this.f0.put(((TLRPC.WallPaper) obj2).id, obj);
                this.simpleActionBar.Z(1, false);
                this.g0 = false;
                this.simpleActionBar.g0();
                y32Var.c(i, true, true);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0() {
        this.a = 0;
        boolean z = this.r;
        if (z == 0) {
            this.uploadImageRow = 0;
            this.a = 2;
            this.b = 1;
            this.h = -1;
            this.n = -1;
        } else if (z == 2) {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = 0;
            this.a = 2;
            this.n = 1;
        } else {
            this.uploadImageRow = -1;
            this.b = -1;
            this.h = -1;
            this.n = -1;
        }
        if (this.b0.isEmpty()) {
            this.c = -1;
        } else {
            int ceil = (int) Math.ceil(r0.size() / this.O);
            this.d = ceil;
            int i = this.a;
            this.c = i;
            this.a = i + ceil;
        }
        if (z == 0) {
            int i2 = this.a;
            this.e = i2;
            this.a = i2 + 2;
            this.f = i2 + 1;
        } else {
            this.e = -1;
            this.f = -1;
        }
        y4d y4dVar = this.H;
        if (y4dVar != null) {
            this.g0 = true;
            y4dVar.f();
        }
    }

    public final void J0() {
        int childCount = this.G.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.G.getChildAt(i);
            if (childAt instanceof y3d) {
                y3d y3dVar = (y3d) childAt;
                for (int i2 = 0; i2 < 5; i2++) {
                    y3dVar.c(i2, false, true);
                }
            }
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.e7));
        hashSet.add(Integer.valueOf(jwb.f7));
        hashSet.add(Integer.valueOf(jwb.m6));
        hashSet.add(Integer.valueOf(jwb.I6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.B6));
        hashSet.add(Integer.valueOf(jwb.i6));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.d6));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        int i = 1;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        paint.setStrokeWidth(am.M(1.0f));
        this.w.setStyle(Paint.Style.STROKE);
        this.w.setColor(855638016);
        this.N = new ao2(getParentActivity(), this, new s4d(this));
        this.hasOwnBackground = true;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        boolean z = this.r;
        if (z == 0) {
            this.simpleActionBar.setTitle(jh6.M0(2131752203, null));
        } else if (z == 2) {
            this.simpleActionBar.setTitle("Channel Wallpaper");
        } else if (z == 1) {
            this.simpleActionBar.setTitle(jh6.M0(2131745312, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new u4d(this));
        boolean z2 = false;
        Object[] objArr = 0;
        if (z == 0) {
            xta a = this.simpleActionBar.D().a(0, R.drawable.outline_header_search);
            a.N();
            a.E0 = new y20(this, (byte) 25);
            this.K = a;
            a.setSearchFieldHint(jh6.M0(2131745472, null));
            wta A = this.simpleActionBar.A();
            A.c(3, R.drawable.msg_forward, am.M(54.0f), jh6.M0(2131750541, null));
            A.c(4, R.drawable.msg_delete, am.M(54.0f), jh6.M0(2131751557, null));
            this.f0.clear();
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.G = ye9Var;
        ye9Var.y1();
        ye9 ye9Var2 = this.G;
        int i2 = jwb.a7;
        hxb.h(i2, getResourceProvider(), ye9Var2);
        this.G.setHorizontalScrollBarEnabled(false);
        this.G.setVerticalScrollBarEnabled(false);
        this.G.setItemAnimator(null);
        this.G.setLayoutAnimation(null);
        ye9 ye9Var3 = this.G;
        xs xsVar = new xs((byte) 19, i, z2);
        this.J = xsVar;
        ye9Var3.setLayoutManager(xsVar);
        frameLayout.addView(this.G, b1f.e(-1, -1, 51));
        ye9 ye9Var4 = this.G;
        y4d y4dVar = new y4d(this, context);
        this.H = y4dVar;
        ye9Var4.setAdapter(y4dVar);
        this.I = new z4d(this, context);
        hxb.H(this.G, jwb.e8, null);
        this.G.setOnItemClickListener(new p4d(this, objArr == true ? 1 : 0));
        this.G.setOnScrollListener(new y6b(this, (byte) 16));
        l54 l54Var = new l54(context, null);
        this.L = l54Var;
        l54Var.setVisibility(8);
        this.L.setShowAtCenter(true);
        hxb.h(i2, null, this.L);
        this.L.setText(jh6.M0(2131747829, null));
        this.G.setEmptyView(this.L);
        frameLayout.addView(this.L, b1f.c(-1.0f, -1));
        I0();
        return this.fragmentView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        boolean z;
        ArrayList arrayList;
        w4d w4dVar;
        HashMap hashMap;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        boolean z3 = true;
        if (i != ru7.j4) {
            if (i != ru7.E4) {
                if (i == ru7.k4) {
                    getMessagesStorage().o0();
                    return;
                }
                return;
            }
            ye9 ye9Var = this.G;
            if (ye9Var != null) {
                ye9Var.m1();
            }
            qta qtaVar = this.simpleActionBar;
            if (qtaVar != null) {
                qtaVar.x(true);
                return;
            }
            return;
        }
        ArrayList arrayList2 = (ArrayList) objArr[0];
        this.d0.clear();
        HashMap hashMap2 = this.e0;
        hashMap2.clear();
        HashMap hashMap3 = this.Z;
        ArrayList arrayList3 = this.c0;
        boolean z4 = this.r;
        HashMap hashMap4 = this.a0;
        ArrayList arrayList4 = this.b0;
        if (z4 != 1 && z4 != 2) {
            arrayList4.clear();
            arrayList3.clear();
            hashMap4.clear();
            ArrayList arrayList5 = this.Y;
            arrayList5.clear();
            hashMap3.clear();
            arrayList5.addAll(arrayList2);
        }
        int size = arrayList2.size();
        int i4 = 0;
        ArrayList arrayList6 = null;
        boolean z5 = z4;
        while (i4 < size) {
            TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList2.get(i4);
            if ("fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                arrayList = arrayList2;
                hashMap = hashMap2;
                z = z5;
            } else {
                if (wallPaper instanceof TLRPC.TL_wallPaper) {
                    TLRPC.Document document = wallPaper.document;
                    if (!(document instanceof TLRPC.TL_documentEmpty)) {
                        if (!wallPaper.pattern || document == null) {
                            z = z5;
                        } else {
                            z = z5;
                            if (!hashMap2.containsKey(Long.valueOf(document.id))) {
                                this.d0.add(wallPaper);
                                hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                            }
                        }
                        hashMap3.put(wallPaper.slug, wallPaper);
                        if (z != z3 && ((!(z2 = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z != 2 || z2) && (jwb.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                            arrayList4.add(wallPaper);
                        }
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                    }
                }
                z = z5;
                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                int i5 = wallPaperSettings4.background_color;
                if (i5 != 0) {
                    int i6 = wallPaperSettings4.second_background_color;
                    if (i6 == 0 || (i3 = wallPaperSettings4.third_background_color) == 0) {
                        arrayList = arrayList2;
                        hashMap = hashMap2;
                        w4dVar = new w4d(i5, i6, wallPaperSettings4.rotation, null);
                    } else {
                        arrayList = arrayList2;
                        w4dVar = new w4d(i5, i6, i3, wallPaperSettings4.fourth_background_color, null);
                        hashMap = hashMap2;
                    }
                    w4dVar.a = wallPaper.slug;
                    w4dVar.h = wallPaperSettings4.intensity / 100.0f;
                    w4dVar.f = am.t1(wallPaperSettings4.rotation, false);
                    w4dVar.k = wallPaper;
                    if (wallPaper.id < 0) {
                        String a = w4dVar.a();
                        if (hashMap4.containsKey(a)) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(wallPaper);
                        } else {
                            arrayList3.add(w4dVar);
                            hashMap4.put(a, w4dVar);
                        }
                    }
                    if (jwb.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0) {
                        arrayList4.add(w4dVar);
                    }
                }
                arrayList = arrayList2;
                hashMap = hashMap2;
            }
            i4++;
            z5 = z;
            hashMap2 = hashMap;
            arrayList2 = arrayList;
            z3 = true;
        }
        if (arrayList6 != null) {
            int size2 = arrayList6.size();
            for (int i7 = 0; i7 < size2; i7++) {
                zk7 messagesStorage = getMessagesStorage();
                messagesStorage.a.b(new ak7(messagesStorage, ((TLRPC.WallPaper) arrayList6.get(i7)).id, (byte) 3));
            }
        }
        this.P = jwb.J0();
        C0();
        F0(false);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ye9 getListViewForSimpleGlass() {
        return this.G;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jxb(this.fragmentView, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.a7));
        arrayList.add(new jxb(this.L, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.L, 2048, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.h6));
        arrayList.add(new jxb(this.L, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.d6));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        this.N.x(i, i2, intent);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ye9 ye9Var = this.G;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        int i = ru7.j4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            ru7.e().b(this, i);
            ru7.e().b(this, ru7.E4);
            ru7.e().b(this, ru7.k4);
            getMessagesStorage().o0();
        } else {
            B0(this.b0, jwb.I.o());
            if (z == 1 && this.d0.isEmpty()) {
                ru7.e().b(this, i);
                getMessagesStorage().o0();
            }
        }
        return super.onFragmentCreate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        int i = ru7.j4;
        boolean z = this.r;
        if (z == 0 || z == 2) {
            z4d z4dVar = this.I;
            if (z4dVar.s != 0) {
                ConnectionsManager.getInstance(z4dVar.F.currentAccount).cancelRequest(z4dVar.s, true);
                z4dVar.s = 0;
            }
            ru7.e().n(this, i);
            ru7.e().n(this, ru7.E4);
            ru7.e().n(this, ru7.k4);
        } else if (z == 1) {
            ru7.e().n(this, i);
        }
        this.N.getClass();
        super.onFragmentDestroy();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        li7.e1();
        dwb dwbVar = jwb.I.j0;
        if (dwbVar != null) {
            String str = dwbVar.c;
            this.P = str;
            if (str == null) {
                this.P = "";
            }
            this.Q = dwbVar.d;
            this.R = dwbVar.e;
            this.S = dwbVar.f;
            this.T = dwbVar.g;
            this.U = dwbVar.h;
            this.V = dwbVar.k;
            this.W = dwbVar.j;
            this.X = dwbVar.i;
        } else {
            this.P = jwb.g1() ? "t" : "d";
            this.Q = 0;
            this.R = 0;
            this.S = 0;
            this.T = 0;
            this.U = 45;
            this.V = 1.0f;
            this.W = false;
            this.X = false;
        }
        C0();
        ye9 ye9Var = this.G;
        if (ye9Var != null) {
            ye9Var.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 11));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void restoreSelfArgs(Bundle bundle) {
        this.N.b = bundle.getString("path");
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void saveSelfArgs(Bundle bundle) {
        String str = (String) this.N.b;
        if (str != null) {
            bundle.putString("path", str);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
