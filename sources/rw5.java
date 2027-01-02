// default package

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.TimeZone;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.webrtc.VideoFrame;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rw5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((VideoFrame.I420Buffer) this.b).release();
                return;
            case 1:
                ek4 ek4Var = (ek4) this.b;
                cz5 cz5Var = (cz5) ek4Var.c;
                if (cz5Var == cz5.b) {
                    ek4Var.a(cz5.a, true);
                    return;
                } else {
                    if (cz5Var == cz5.c) {
                        ek4Var.a(cz5.d, true);
                        return;
                    }
                    return;
                }
            case 2:
                wz5 wz5Var = ((ue8) this.b).F1;
                if (wz5Var != null) {
                    wz5Var.E0();
                    return;
                }
                return;
            case 3:
                ((o11) this.b).b();
                return;
            case 4:
                ((LaunchActivity) ((o53) this.b).b).E0.setVisibility(8);
                return;
            case 5:
                m36 m36Var = (m36) this.b;
                LaunchActivity launchActivity = m36Var.c;
                launchActivity.R0 = false;
                boolean z = launchActivity.Q0;
                launchActivity.F();
                if (z != launchActivity.Q0) {
                    m36Var.requestLayout();
                    return;
                }
                return;
            case 6:
                u56 u56Var = (u56) ((xc) this.b).d;
                u56Var.q1.presentFragment(tza.k0(true, u56Var.a1()));
                return;
            case 7:
                l76 l76Var = (l76) this.b;
                v19 v19Var = l76Var.d;
                if (v19Var != null) {
                    l76Var.p0(v19Var.getCurrentLink());
                    return;
                }
                return;
            case 8:
                fa6 fa6Var = (fa6) this.b;
                long uptimeMillis = SystemClock.uptimeMillis();
                ArrayList arrayList = fa6Var.a;
                ArrayList arrayList2 = new ArrayList(arrayList);
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    ea6 ea6Var = (ea6) obj;
                    if (ea6Var.b && uptimeMillis - ea6Var.c > 5000) {
                        arrayList.remove(ea6Var);
                        fa6Var.removeView(ea6Var);
                    }
                }
                rw5 rw5Var = fa6Var.h;
                fa6Var.removeCallbacks(rw5Var);
                if (arrayList.isEmpty()) {
                    return;
                }
                fa6Var.postDelayed(rw5Var, 500L);
                return;
            case 9:
                ya6 ya6Var = (ya6) this.b;
                ArrayList arrayList3 = ya6Var.s;
                rw5 rw5Var2 = ya6Var.I;
                if (rw5Var2 != null) {
                    pm.r(rw5Var2);
                    ya6Var.I = null;
                }
                int currentTime = ConnectionsManager.getInstance(ya6Var.R).getCurrentTime();
                for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                    xa6 xa6Var = (xa6) arrayList3.get(size2);
                    ArrayList arrayList4 = xa6Var.f;
                    int size3 = arrayList4.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size3) {
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            wa6 wa6Var = (wa6) obj2;
                            long j = wa6Var.g;
                            if (j <= 0 || currentTime - wa6Var.d > czh.b(xa6Var.a, (int) j, 0)) {
                            }
                        } else {
                            arrayList3.remove(size2);
                        }
                    }
                }
                Collections.sort(arrayList3, new ia6(ya6Var, (byte) 0));
                ya6Var.n.O(true);
                ya6Var.t(true);
                ya6Var.l();
                return;
            case 10:
                bh8 bh8Var = ((jb6) this.b).e.a;
                if (bh8Var != null) {
                    bh8Var.e();
                    return;
                }
                return;
            case 11:
                ((SurfaceTexture) this.b).release();
                return;
            case 12:
                oc6 oc6Var = (oc6) this.b;
                int i3 = LocalTranslate.a;
                oc6Var.f = true;
                LinkedList linkedList = LocalTranslate.b;
                synchronized (linkedList) {
                    linkedList.remove(oc6Var);
                }
                return;
            case 13:
                HashMap hashMap = (HashMap) this.b;
                try {
                    ArrayList arrayList5 = new ArrayList();
                    for (Map.Entry entry : hashMap.entrySet()) {
                        String str = (String) entry.getKey();
                        if (xc6.i(str) && !xc6.j.containsKey(str)) {
                            if (!((String) entry.getValue()).equals(rd7.g1().getString("ltr_stamp_" + str, null))) {
                                arrayList5.add(str);
                            }
                        }
                    }
                    if (arrayList5.isEmpty()) {
                        return;
                    }
                    xc4.b("LocalTranslate: new packs on the server, dropping " + arrayList5);
                    LocalTranslate.j();
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    int size4 = arrayList5.size();
                    int i4 = 0;
                    while (i4 < size4) {
                        Object obj3 = arrayList5.get(i4);
                        i4++;
                        String str2 = (String) obj3;
                        xc6.h(str2).delete();
                        edit.remove("ltr_stamp_" + str2);
                    }
                    edit.apply();
                    xc6.n();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 14:
                if (((md6) ((il) this.b).b).p0().getTimeZone().equals(TimeZone.getDefault())) {
                    return;
                }
                md6.D0().Y0();
                return;
            case 15:
                try {
                    a89 currentListView = ((oe6) this.b).c0.U0.getCurrentListView();
                    if (currentListView == null || currentListView.getAdapter() == null) {
                        return;
                    }
                    currentListView.getAdapter().f();
                    return;
                } catch (Throwable unused) {
                    return;
                }
            case 16:
                EditTextBoldCursor[] editTextBoldCursorArr = ((eh6) this.b).b;
                if (editTextBoldCursorArr != null) {
                    editTextBoldCursorArr[0].requestFocus();
                    EditTextBoldCursor editTextBoldCursor = editTextBoldCursorArr[0];
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    pm.J3(editTextBoldCursorArr[0]);
                    return;
                }
                return;
            case 17:
                ih6 ih6Var = (ih6) this.b;
                p39 p39Var = ih6Var.e;
                EditTextBoldCursor editTextBoldCursor2 = ih6Var.a;
                if (editTextBoldCursor2 != null) {
                    editTextBoldCursor2.requestFocus();
                    editTextBoldCursor2.setSelection(editTextBoldCursor2.length());
                    ih6Var.H.d2(editTextBoldCursor2);
                    p39Var.getAnimatedDrawable().J(0, false, false);
                    p39Var.d();
                    return;
                }
                return;
            case 18:
                ((p39) this.b).d();
                return;
            case 19:
                ox3 ox3Var = (ox3) this.b;
                double currentTimeMillis = System.currentTimeMillis();
                qh6 qh6Var = (qh6) ox3Var.b;
                double d = qh6Var.U;
                si6 si6Var = qh6Var.w;
                qh6Var.U = currentTimeMillis;
                int i5 = (int) (qh6Var.T - (currentTimeMillis - d));
                qh6Var.T = i5;
                if (i5 >= 1000) {
                    int i6 = i5 / 1000;
                    int i7 = i6 / 60;
                    int i8 = i6 - (i7 * 60);
                    si6Var.setTextSize(1, 13.0f);
                    int i9 = qh6Var.I;
                    if (i9 == 4 || i9 == 3 || i9 == 11) {
                        si6Var.setText(md6.a0(null, null, 2131752572, Integer.valueOf(i7), Integer.valueOf(i8)));
                        return;
                    } else {
                        if (i9 == 2) {
                            si6Var.setText(md6.a0(null, null, 2131744788, Integer.valueOf(i7), Integer.valueOf(i8)));
                            return;
                        }
                        return;
                    }
                }
                qh6Var.q();
                int i10 = qh6Var.I;
                if (i10 == 3 || i10 == 4 || i10 == 2 || i10 == 11) {
                    si6Var.setTextSize(1, 15.0f);
                    int i11 = qh6Var.I;
                    if (i11 == 4) {
                        si6Var.setText(md6.M0(2131745706, null));
                    } else if (i11 == 15) {
                        si6Var.setText(md6.M0(2131751370, null));
                    } else if (i11 == 11 || i11 == 3) {
                        si6Var.setText(md6.M0(2131745705, null));
                    } else {
                        si6Var.setText(pm.J2(md6.M0(2131745707, null), true, 0.0f, 0.0f));
                    }
                    int i12 = eve.J9;
                    fwe.X(si6Var, i12, null);
                    si6Var.setTag(R.id.color_key_tag, Integer.valueOf(i12));
                    return;
                }
                return;
            case 20:
                ti6 ti6Var = (ti6) this.b;
                double currentTimeMillis2 = System.currentTimeMillis();
                ui6 ui6Var = ti6Var.b;
                double d2 = currentTimeMillis2 - ui6Var.h0;
                ui6Var.h0 = currentTimeMillis2;
                int i13 = (int) (ui6Var.f0 - d2);
                ui6Var.f0 = i13;
                if (i13 <= 1000) {
                    ui6Var.setProblemTextVisible(true);
                    ui6Var.w.setVisibility(8);
                    si6 si6Var2 = ui6Var.y;
                    if (si6Var2 != null) {
                        si6Var2.setVisibility(0);
                    }
                    ui6Var.s();
                    return;
                }
                return;
            case 21:
                ti6 ti6Var2 = (ti6) this.b;
                double currentTimeMillis3 = System.currentTimeMillis();
                ui6 ui6Var2 = ti6Var2.b;
                double d3 = ui6Var2.g0;
                si6 si6Var3 = ui6Var2.w;
                ui6Var2.g0 = currentTimeMillis3;
                int i14 = (int) (ui6Var2.e0 - (currentTimeMillis3 - d3));
                ui6Var2.e0 = i14;
                if (i14 < 1000) {
                    ui6Var2.t();
                    int i15 = ui6Var2.m0;
                    if (i15 == 3 || i15 == 4 || i15 == 2 || i15 == 17 || i15 == 16 || i15 == 11) {
                        if (i15 == 4) {
                            si6Var3.setText(md6.M0(2131745706, "RequestCallButton"));
                        } else if (i15 == 11 || i15 == 3) {
                            si6Var3.setText(md6.M0(2131745705, null));
                        } else {
                            si6Var3.setText(md6.M0(2131745704, "RequestSmsButton"));
                        }
                        int i16 = eve.J9;
                        fwe.X(si6Var3, i16, null);
                        si6Var3.setTag(R.id.color_key_tag, Integer.valueOf(i16));
                        return;
                    }
                    return;
                }
                int i17 = i14 / 1000;
                int i18 = i17 / 60;
                int i19 = i17 - (i18 * 60);
                int i20 = ui6Var2.m0;
                if (i20 == 4 || i20 == 3 || i20 == 11) {
                    si6Var3.setText(md6.a0("CallAvailableIn", null, 2131752573, Integer.valueOf(i18), Integer.valueOf(i19)));
                    return;
                }
                if (ui6Var2.l0 == 2 && (i20 == 2 || i20 == 17 || i20 == 16)) {
                    si6Var3.setText(md6.a0("ResendSmsAvailableIn", null, 2131745647, Integer.valueOf(i18), Integer.valueOf(i19)));
                    return;
                } else {
                    if (i20 == 2 || i20 == 17 || i20 == 16) {
                        si6Var3.setText(md6.a0("SmsAvailableIn", null, 2131744789, Integer.valueOf(i18), Integer.valueOf(i19)));
                        return;
                    }
                    return;
                }
            case 22:
                ((x95) this.b).run();
                return;
            case 23:
                ((el6) this.b).q();
                return;
            case 24:
                gm6 gm6Var = (gm6) this.b;
                gm6Var.k = false;
                gm6Var.e();
                return;
            case 25:
                hn6 hn6Var = (hn6) this.b;
                if (hn6Var.d) {
                    hn6Var.e = true;
                    hn6Var.r = false;
                    hn6Var.f = 0.0f;
                    hn6Var.h = SystemClock.uptimeMillis();
                    hn6Var.invalidate();
                    return;
                }
                return;
            case 26:
                ((tp6) this.b).e();
                return;
            case 27:
                mi4 mi4Var = (mi4) this.b;
                if (mi4Var.b) {
                    return;
                }
                mi4Var.b = true;
                mi4Var.c = null;
                mi4Var.e = null;
                x65 x65Var = (x65) mi4Var.d;
                mi4Var.d = null;
                if (x65Var != null) {
                    x65Var.run();
                    return;
                }
                return;
            case 28:
                aq6 aq6Var = (aq6) this.b;
                try {
                    ci6 ci6Var = new ci6();
                    ci6Var.b = aq6Var;
                    Thread thread = new Thread(ci6Var, "VideoConvertRunnable");
                    thread.start();
                    thread.join();
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            default:
                jq7.e().k(jq7.Y4, 0, (dsb) this.b, 7);
                return;
        }
    }
}
