// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.LongSparseArray;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.telegram.messenger.AppStartReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.b;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ud implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ud(byte b) {
        this.a = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 3;
        int i = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                int i2 = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                e T = LaunchActivity.T();
                if (T != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    T.showAsSheet(new PremiumPreviewFragment(0, "schedule_repeat"), uh0Var);
                    return;
                }
                return;
            case 2:
                pm.r(en.w);
                try {
                    if (en.r != null) {
                        for (int i3 = 0; i3 < en.r.size(); i3++) {
                            LongSparseArray longSparseArray = (LongSparseArray) en.r.valueAt(i3);
                            int i4 = 0;
                            while (i4 < longSparseArray.size()) {
                                if (!((en) longSparseArray.valueAt(i4)).a) {
                                    longSparseArray.removeAt(i4);
                                    i4--;
                                }
                                i4++;
                            }
                        }
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    boolean z = n21.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                oia.s();
                if (oia.q.length() > 0) {
                    oia.v = true;
                    oia.z();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new ud((byte) 7));
                return;
            case 5:
                boolean z2 = qe4.j;
                StringBuilder sb = new StringBuilder();
                for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                    Thread key = entry.getKey();
                    StackTraceElement[] value = entry.getValue();
                    sb.append("Thread: ");
                    sb.append(key.getName());
                    sb.append("\n");
                    for (StackTraceElement stackTraceElement : value) {
                        sb.append("\tat ");
                        sb.append(stackTraceElement);
                        sb.append("\n");
                    }
                    sb.append("\n\n");
                }
                qe4.d("ANR thread dump\n".concat(sb.toString()));
                qe4.j();
                qe4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (io3 io3Var : DictationAsr.k0()) {
                        if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
                            DictationLid.a(context, true, false);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 8:
                if (((b) a.k()).hasServices()) {
                    ((b) a.k()).onRequestPushToken();
                    return;
                }
                if (n21.a) {
                    a.k();
                    qe4.b("No valid Google Play Services APK found.");
                }
                oia.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                yq yqVar = zl0.B;
                if (yqVar != null) {
                    ArrayList arrayList = null;
                    while (i < zl0.y) {
                        if (((Bitmap[]) yqVar.d)[i] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) yqVar.d)[i]);
                        }
                        ((Bitmap[]) yqVar.d)[i] = null;
                        ((or5[]) yqVar.c)[i] = null;
                        i++;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new lg(arrayList, b));
                    }
                    zl0.B = null;
                    return;
                }
                return;
            case 10:
                return;
            case 11:
                Utilities.e.b(new ud((byte) 13));
                return;
            case 12:
                ArrayList arrayList2 = new ArrayList();
                LongSparseArray longSparseArray2 = new LongSparseArray();
                try {
                    File file = new File(le4.B(4), "webhistory.dat");
                    if (file.exists()) {
                        SerializedData serializedData = new SerializedData(file);
                        long readInt64 = serializedData.readInt64(true);
                        for (long j = 0; j < readInt64; j++) {
                            u11 u11Var = new u11();
                            u11Var.readParams(serializedData, true);
                            arrayList2.add(u11Var);
                            longSparseArray2.put(u11Var.a, u11Var);
                        }
                    }
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                pm.h3(new p11(arrayList2, longSparseArray2, b2));
                return;
            case 13:
                try {
                    File file2 = new File(le4.B(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = p4h.c.size();
                    SerializedData serializedData2 = new SerializedData(true);
                    serializedData2.writeInt64(size);
                    ArrayList arrayList3 = p4h.c;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList3.get(i6);
                        i6++;
                        ((u11) obj).serializeToStream(serializedData2);
                    }
                    SerializedData serializedData3 = new SerializedData(serializedData2.length());
                    serializedData3.writeInt64(size);
                    ArrayList arrayList4 = p4h.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        ((u11) obj2).serializeToStream(serializedData3);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData3.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        qe4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    qe4.g(e3, true);
                    return;
                }
            case 14:
                LaunchActivity launchActivity = LaunchActivity.N1;
                if (launchActivity == null || launchActivity.isFinishing()) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW_DOWNLOADS");
                intent.setFlags(268468224);
                LaunchActivity.N1.startActivity(intent);
                return;
            case 15:
                e R = LaunchActivity.R();
                if (R != null) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("user_id", zhf.h(R.getCurrentAccount()).e());
                    R.presentFragment(new wu1(bundle));
                    return;
                }
                return;
            case 16:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", zhf.h(R2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    R2.presentFragment(new wu1(bundle2));
                    return;
                }
                return;
            case 17:
                l99.b(true);
                return;
            case 18:
                ws7 e4 = ws7.e();
                Boolean bool = Boolean.TRUE;
                e4.k(ws7.w4, Boolean.FALSE, bool, bool);
                return;
            case 19:
                float f = ChatActivityEnterView.s9;
                return;
            case 20:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 21:
                MediaController.x().A0(0, 0, false, false);
                return;
            case 22:
                ws7.e().k(ws7.m1, 512);
                return;
            case 23:
                PhotoViewer.q0().A(false, false);
                return;
            case 24:
                PhotoViewer.q0().A(false, false);
                return;
            case 25:
                break;
            case 26:
                return;
            case 27:
                z4b.y0();
                return;
            case 28:
                return;
            default:
                io3[] io3VarArr = DictationAsr.a;
                ArrayList arrayList5 = new ArrayList(DictationAsr.h);
                int size4 = arrayList5.size();
                while (i < size4) {
                    Object obj3 = arrayList5.get(i);
                    i++;
                    ((Runnable) obj3).run();
                }
                return;
        }
        while (i < 4) {
            if (zhf.h(i).o()) {
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
                Utilities.e.b(new yu2(uv2.r(i), b));
            }
            i++;
        }
    }

    public /* synthetic */ ud(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
