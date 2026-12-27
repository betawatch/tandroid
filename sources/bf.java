// default package

import android.os.Looper;
import android.util.SparseArray;
import android.util.StateSet;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bf(int i, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:324:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x050a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        int i2;
        int i3;
        File file;
        int i4;
        long j2;
        int i5;
        long j3;
        long j4;
        long j5;
        CharSequence X2;
        int i6;
        byte b = this.a;
        int i7 = 3;
        int i8 = 4;
        int i9 = 1;
        boolean z = false;
        boolean z2 = false;
        int i10 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cf cfVar = (cf) obj;
                if (cfVar.b && cfVar.e == i10) {
                    df dfVar = cfVar.j;
                    int i11 = df.n1;
                    dfVar.c();
                    break;
                }
                break;
            case 1:
                pj6 pj6Var = (pj6) obj;
                ArrayList v = b03.r(i10).v(11);
                String M0 = qo6.M0(2131751164, null);
                if (v != null && !v.isEmpty()) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < v.size()) {
                            if (v.get(i12) instanceof TLRPC.TL_privacyValueAllowContacts) {
                                M0 = qo6.M0(2131751164, null);
                            } else {
                                if ((v.get(i12) instanceof TLRPC.TL_privacyValueAllowAll) || (v.get(i12) instanceof TLRPC.TL_privacyValueDisallowAll)) {
                                    M0 = qo6.M0(2131751165, null);
                                }
                                i12++;
                            }
                        }
                    }
                }
                pj6Var.setText(an.J2(an.S2(M0, -1, 0, new ng(v, (byte) 0), null), true, an.M(2.6666667f), an.M(0.66f)));
                break;
            case 2:
                e38.f(i10).k(4, new Object[0]);
                an.i3(new pg((rs7) obj, (byte) 1), 250L);
                break;
            case 3:
                kq7.w1(i10).j3(0, ((TLRPC.Chat) obj).id, true);
                break;
            case 4:
                ((p20) obj).b.onAudioFocusChange(i10);
                break;
            case 5:
                f60 f60Var = (f60) ((sa7) obj).c;
                String str = ghe.a;
                t35 t35Var = ((nd4) f60Var).a.C;
                md4 md4Var = new md4(i10);
                t35Var.getClass();
                i4h.q(Looper.myLooper() == ((a1c) t35Var.c).a.getLooper());
                t35Var.a++;
                t35Var.m(new y20(t35Var, md4Var, (byte) 7));
                t35Var.t(Integer.valueOf(i10));
                break;
            case 6:
                File file2 = (File) obj;
                Set set = l90.a;
                long currentTimeMillis = System.currentTimeMillis();
                if (a41.a) {
                    mk4.b("checkKeepMedia start task");
                }
                ArrayList arrayList = new ArrayList();
                int i13 = 0;
                boolean z3 = false;
                while (i13 < 4) {
                    if (mfe.h(i13).o()) {
                        t81 t81Var = mfe.h(i13).getMessagesController().n4;
                        arrayList.add(t81Var);
                        if (t81Var.e().size() > 0) {
                            z3 = true;
                        }
                    }
                    i13++;
                    z3 = z3;
                }
                int[] iArr = new int[4];
                boolean z4 = true;
                long j6 = Long.MAX_VALUE;
                for (int i14 = 0; i14 < 4; i14++) {
                    int i15 = pxa.q().getInt(ayb.i(i14, "keep_media_type_"), t81.b(i14));
                    iArr[i14] = i15;
                    if (i15 != 2) {
                        z4 = false;
                    }
                    long a = t81.a(i15);
                    if (a < j6) {
                        j6 = a;
                    }
                }
                if (z3) {
                    z4 = false;
                }
                SparseArray h = nz5.z().h();
                long j7 = 0;
                int i16 = 0;
                int i17 = 0;
                while (i16 < h.size()) {
                    if (z4 && (h.keyAt(i16) == i9 || h.keyAt(i16) == i7)) {
                        i4 = i7;
                        j2 = currentTimeMillis;
                        i5 = i9;
                    } else {
                        int i18 = h.keyAt(i16) == i8 ? i9 : 0;
                        try {
                            File[] listFiles = ((File) h.valueAt(i16)).listFiles();
                            i4 = i7;
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                if (listFiles != null) {
                                    for (int i19 = 0; i19 < listFiles.length; i19++) {
                                        if (!listFiles[i19].isDirectory() && !set.contains(listFiles[i19].getAbsolutePath())) {
                                            arrayList2.add(new s81(listFiles[i19]));
                                        }
                                    }
                                }
                                for (int i20 = 0; i20 < arrayList.size(); i20++) {
                                    ((t81) arrayList.get(i20)).g(arrayList2);
                                }
                                int i21 = 0;
                                while (i21 < arrayList2.size()) {
                                    s81 s81Var = (s81) arrayList2.get(i21);
                                    boolean z5 = s81Var.d;
                                    File file3 = s81Var.a;
                                    try {
                                        if (z5) {
                                            j4 = t81.a(iArr[i4]);
                                            j2 = currentTimeMillis;
                                        } else {
                                            j2 = currentTimeMillis;
                                            int i22 = s81Var.b;
                                            if (i22 == 2) {
                                                continue;
                                            } else {
                                                if (i22 >= 0) {
                                                    j3 = t81.a(i22);
                                                } else {
                                                    int i23 = s81Var.c;
                                                    if (i23 >= 0) {
                                                        j3 = t81.a(iArr[i23]);
                                                    } else if (i18 == 0) {
                                                        j3 = j6;
                                                    } else {
                                                        continue;
                                                    }
                                                }
                                                if (j3 != Long.MAX_VALUE) {
                                                    j4 = j3;
                                                } else {
                                                    continue;
                                                }
                                            }
                                            i21++;
                                            currentTimeMillis = j2;
                                        }
                                        long lastUsageFileTime = Utilities.getLastUsageFileTime(file3.getAbsolutePath());
                                        if (lastUsageFileTime > 316000000 && lastUsageFileTime < j5 && !set.contains(file3.getPath())) {
                                            try {
                                                if (a41.a) {
                                                    i17++;
                                                    j7 += file3.length();
                                                }
                                                file3.delete();
                                            } catch (Exception e) {
                                                mk4.g(e, true);
                                            }
                                        }
                                        i21++;
                                        currentTimeMillis = j2;
                                    } catch (Throwable th) {
                                        th = th;
                                        i5 = 1;
                                        mk4.g(th, true);
                                        i16++;
                                        i9 = i5;
                                        i7 = i4;
                                        currentTimeMillis = j2;
                                        i8 = 4;
                                    }
                                    j5 = i10 - j4;
                                }
                                j2 = currentTimeMillis;
                                i5 = 1;
                            } catch (Throwable th2) {
                                th = th2;
                                j2 = currentTimeMillis;
                                i5 = 1;
                                mk4.g(th, true);
                                i16++;
                                i9 = i5;
                                i7 = i4;
                                currentTimeMillis = j2;
                                i8 = 4;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            i4 = i7;
                        }
                    }
                    i16++;
                    i9 = i5;
                    i7 = i4;
                    currentTimeMillis = j2;
                    i8 = 4;
                }
                long j8 = currentTimeMillis;
                int i24 = i9;
                int i25 = pxa.q().getInt("cache_limit", ConnectionsManager.DEFAULT_DATACENTER_ID);
                if (i25 != Integer.MAX_VALUE) {
                    long j9 = i25 == i24 ? 314572800L : (i25 << 20) * 1000;
                    long j10 = 0;
                    for (int i26 = 0; i26 < h.size(); i26++) {
                        j10 += Utilities.getDirSize(((File) h.valueAt(i26)).getAbsolutePath(), 0, true);
                    }
                    if (j10 > j9) {
                        ArrayList arrayList3 = new ArrayList();
                        for (int i27 = 0; i27 < h.size(); i27++) {
                            l90.a((File) h.valueAt(i27), arrayList3);
                        }
                        for (int i28 = 0; i28 < arrayList.size(); i28++) {
                            ((t81) arrayList.get(i28)).g(arrayList3);
                        }
                        Collections.sort(arrayList3, new wa((byte) 4));
                        j = 0;
                        int i29 = 0;
                        i2 = 0;
                        i3 = 0;
                        while (true) {
                            if (i29 < arrayList3.size()) {
                                if (((k90) arrayList3.get(i29)).b == 2) {
                                    i = i17;
                                } else {
                                    i = i17;
                                    if (((k90) arrayList3.get(i29)).e <= 0) {
                                        i2++;
                                    } else {
                                        long length = ((k90) arrayList3.get(i29)).a.length();
                                        j10 -= length;
                                        i3++;
                                        j += length;
                                        try {
                                            ((k90) arrayList3.get(i29)).a.delete();
                                        } catch (Exception unused) {
                                        }
                                        if (j10 >= j9) {
                                        }
                                    }
                                }
                                i29++;
                                i17 = i;
                            } else {
                                i = i17;
                            }
                        }
                        file = new File(file2, "acache");
                        if (file.exists()) {
                            try {
                                Utilities.clearDir(file.getAbsolutePath(), 0, i10 - 86400, false);
                            } catch (Throwable th4) {
                                mk4.g(th4, true);
                            }
                        }
                        kq7.g1().edit().putInt("lastKeepMediaCheckTime", pxa.F).apply();
                        if (!a41.a) {
                            mk4.b("checkKeepMedia task end time " + (System.currentTimeMillis() - j8) + " auto deleted info: files " + i + " size " + an.j0(j7, false, false) + "   deleted by size limit info: files " + i3 + " size " + an.j0(j, false, false) + " unknownTimeFiles " + i2);
                            break;
                        }
                    }
                }
                i = i17;
                j = 0;
                i2 = 0;
                i3 = 0;
                file = new File(file2, "acache");
                if (file.exists()) {
                }
                kq7.g1().edit().putInt("lastKeepMediaCheckTime", pxa.F).apply();
                if (!a41.a) {
                }
                break;
            case 7:
                ((o90) ((g4a) obj).b).i0(i10, true);
                break;
            case 8:
                ((s90) obj).u(i10);
                break;
            case 9:
                bg0 bg0Var = (bg0) obj;
                if (bg0Var.b) {
                    qhe qheVar = bg0Var.d;
                    if (qheVar != null) {
                        qheVar.a(Boolean.valueOf(i10 < 300));
                        try {
                            bg0Var.a.performHapticFeedback(3);
                        } catch (Exception unused2) {
                        }
                    }
                    bg0Var.c = true;
                    int max = Math.max(50, i10 - 100);
                    an.i3(new bf((Object) bg0Var, max, (byte) 9), max);
                    break;
                }
                break;
            case 10:
                df[] dfVarArr = (df[]) obj;
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    try {
                        dfVar2.setOnCancelListener(new d31(i10, z ? 1 : 0));
                        dfVarArr[0].show();
                        break;
                    } catch (Exception unused3) {
                        return;
                    }
                }
                break;
            case 11:
                re1 re1Var = (re1) obj;
                ns5 ns5Var = re1Var.g1;
                if (re1Var.e1 != i10) {
                    re1Var.setTimer(i10);
                    qhe qheVar2 = re1Var.u1;
                    if (qheVar2 != null) {
                        qheVar2.a(Integer.valueOf(i10));
                    }
                    if (i10 == 0) {
                        X2 = qo6.M0(re1Var.t1 ? 2131743575 : 2131743580, null);
                        ns5Var.h = re1Var.getMeasuredWidth();
                        ns5Var.r(false);
                        ns5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ns5Var.i0 = an.M(0.0f);
                        ns5Var.h0 = -an.M(1.0f);
                    } else if (i10 == Integer.MAX_VALUE) {
                        X2 = qo6.M0(re1Var.t1 ? 2131743574 : 2131743579, null);
                        ns5Var.h = re1Var.getMeasuredWidth();
                        ns5Var.r(false);
                        ns5Var.o(13.0f, 4.0f, 10.0f, 4.0f);
                        ns5Var.i0 = an.M(0.0f);
                        ns5Var.h0 = -an.M(1.0f);
                    } else if (i10 > 0) {
                        X2 = an.X2(qo6.G(i10, re1Var.t1 ? "TimerPeriodVideoSetSeconds" : "TimerPeriodPhotoSetSeconds", new Object[0]));
                        ns5Var.r(true);
                        ns5Var.h = ns5.a(X2, ns5Var.getTextPaint());
                        ns5Var.o(12.0f, 7.0f, 11.0f, 7.0f);
                        ns5Var.i0 = an.M(2.0f);
                        ns5Var.h0 = 0.0f;
                    }
                    ns5Var.setTranslationY(((-Math.min(an.M(34.0f), re1Var.getEditTextHeight())) - an.M(14.0f)) * (re1Var instanceof is8 ? -1.0f : 1.0f));
                    ns5Var.v(X2);
                    qj9 qj9Var = new qj9(i10 > 0 ? R.raw.fire_on : R.raw.fire_off, an.M(34.0f), an.M(34.0f));
                    qj9Var.start();
                    ns5Var.n(qj9Var);
                    ns5Var.y();
                    re1Var.r1 = false;
                    an.r(re1Var.s1);
                    re1Var.invalidate();
                    break;
                }
                break;
            case 12:
                ((te1) obj).a(Integer.valueOf(i10));
                break;
            case 13:
                ((te1) obj).a(Integer.valueOf(i10));
                break;
            case 14:
                ((em1) obj).f.c(i10);
                break;
            case 15:
                rx1 rx1Var = ((ws1) obj).g;
                if (rx1Var.Gc == i10) {
                    rx1Var.sb();
                    break;
                }
                break;
            case 16:
                rx1 rx1Var2 = ((xs1) obj).g;
                if (rx1Var2.Gc == i10) {
                    rx1Var2.sb();
                    break;
                }
                break;
            case 17:
                ((dt1) obj).a.l(this.b, 0, true, 0, true, 0);
                break;
            case 18:
                rx1 rx1Var3 = ((ws1) obj).g;
                if (rx1Var3.Gc == i10) {
                    rx1Var3.sb();
                    break;
                }
                break;
            case 19:
                rx1 rx1Var4 = ((xs1) obj).g;
                if (rx1Var4.Gc == i10) {
                    rx1Var4.sb();
                    break;
                }
                break;
            case 20:
                rx1 rx1Var5 = ((xs1) obj).g;
                if (rx1Var5.Gc == i10) {
                    rx1Var5.sb();
                    break;
                }
                break;
            case 21:
                rx1 rx1Var6 = ((ew1) obj).s0;
                rx1Var6.G0.g1(i10, rx1Var6.T4);
                break;
            case 22:
                i6 = ((e) ((bx1) obj).a).currentAccount;
                ConnectionsManager.getInstance(i6).cancelRequest(i10, true);
                break;
            case 23:
                ((eue) obj).a(Integer.valueOf(i10));
                break;
            case 24:
                ((eue) obj).a(Integer.valueOf(i10));
                break;
            case 25:
                qi4 qi4Var = (qi4) obj;
                String i30 = ni4.i(i10);
                if (i30 != null) {
                    ni4.e.postRunnable(new hi4(i30, qi4Var, z2 ? 1 : 0));
                    break;
                }
                break;
            case 26:
                n92 n92Var = (n92) obj;
                UndoView undoView = n92Var.T.Q;
                if (i10 == n92Var.S && undoView.isShown()) {
                    undoView.d(1, true);
                    break;
                }
                break;
            case 27:
                kb5 kb5Var = (kb5) obj;
                kb5Var.getClass();
                try {
                    ((pt1) kb5Var.a).scrollBy(0, i10);
                    break;
                } catch (Throwable th5) {
                    mk4.g(th5, true);
                    return;
                }
            case 28:
                wf2 wf2Var = ((gf2) obj).a;
                int i31 = wf2Var.T5;
                if (i10 == i31) {
                    qr0 qr0Var = (qr0) wf2Var.O5.get(i31);
                    if (qr0Var != null) {
                        e4a e4aVar = qr0Var.s;
                        if (e4aVar != null) {
                            e4aVar.setState(StateSet.NOTHING);
                        }
                        qr0Var.c(false);
                        if (!wf2Var.W5.r1) {
                            if (qr0Var.j != null) {
                                wf2Var.k();
                            } else if (qr0Var.i != null) {
                                wf2Var.k();
                                pf2 pf2Var = wf2Var.rb;
                                if (pf2Var != null) {
                                    pf2Var.l0(wf2Var, qr0Var.i);
                                }
                            }
                        }
                    }
                    wf2Var.T5 = -1;
                    wf2Var.z2();
                    break;
                }
                break;
            default:
                ConnectionsManager.lambda$onUpdateConfig$18(i10, (TLRPC.TL_config) obj);
                break;
        }
    }

    public /* synthetic */ bf(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
