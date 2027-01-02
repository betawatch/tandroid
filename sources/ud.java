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
import org.telegram.tgnet.SerializedSizeCalculator;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    T.showAsSheet(new PremiumPreviewFragment(0, "schedule_repeat"), th0Var);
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
                    boolean z = i21.a;
                    return;
                }
            case 3:
                int i5 = AppStartReceiver.a;
                yda.s();
                if (yda.q.length() > 0) {
                    yda.v = true;
                    yda.z();
                }
                a.w();
                return;
            case 4:
                Utilities.e.b(new ud((byte) 7));
                return;
            case 5:
                boolean z2 = xc4.j;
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
                xc4.d("ANR thread dump\n".concat(sb.toString()));
                xc4.j();
                xc4.c(false);
                return;
            case 6:
                a.w();
                return;
            case 7:
                z.d(a.b);
                Context context = a.b;
                ExecutorService executorService = DictationLid.a;
                if (context != null) {
                    for (ym3 ym3Var : DictationAsr.k0()) {
                        if (DictationAsr.M(ym3Var) && DictationAsr.U(ym3Var)) {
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
                if (i21.a) {
                    a.k();
                    xc4.b("No valid Google Play Services APK found.");
                }
                yda.g = "__NO_GOOGLE_PLAY_SERVICES__";
                a.k();
                PushListenerController.sendRegistrationToServer(2, null);
                return;
            case 9:
                yq yqVar = wl0.B;
                if (yqVar != null) {
                    ArrayList arrayList = null;
                    while (i < wl0.y) {
                        if (((Bitmap[]) yqVar.d)[i] != null) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(((Bitmap[]) yqVar.d)[i]);
                        }
                        ((Bitmap[]) yqVar.d)[i] = null;
                        ((qp5[]) yqVar.c)[i] = null;
                        i++;
                    }
                    if (arrayList != null) {
                        Utilities.e.b(new og(arrayList, b));
                    }
                    wl0.B = null;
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
                    File file = new File(sc4.B(4), "webhistory.dat");
                    if (file.exists()) {
                        SerializedData serializedData = new SerializedData(file);
                        long readInt64 = serializedData.readInt64(true);
                        for (long j = 0; j < readInt64; j++) {
                            p11 p11Var = new p11();
                            p11Var.readParams(serializedData, true);
                            arrayList2.add(p11Var);
                            longSparseArray2.put(p11Var.a, p11Var);
                        }
                    }
                } catch (Exception e) {
                    xc4.g(e, true);
                }
                pm.h3(new k11(arrayList2, longSparseArray2, b2));
                return;
            case 13:
                try {
                    File file2 = new File(sc4.B(4), "webhistory.dat");
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    long size = j4h.c.size();
                    SerializedSizeCalculator serializedSizeCalculator = new SerializedSizeCalculator();
                    serializedSizeCalculator.writeInt64(size);
                    ArrayList arrayList3 = j4h.c;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj = arrayList3.get(i6);
                        i6++;
                        ((p11) obj).serializeToStream(serializedSizeCalculator);
                    }
                    SerializedData serializedData2 = new SerializedData(serializedSizeCalculator.length());
                    serializedData2.writeInt64(size);
                    ArrayList arrayList4 = j4h.c;
                    int size3 = arrayList4.size();
                    while (i < size3) {
                        Object obj2 = arrayList4.get(i);
                        i++;
                        ((p11) obj2).serializeToStream(serializedData2);
                    }
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file2);
                        fileOutputStream.write(serializedData2.toByteArray());
                        fileOutputStream.close();
                        return;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        return;
                    }
                } catch (Exception e3) {
                    xc4.g(e3, true);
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
                    bundle.putLong("user_id", yhf.h(R.getCurrentAccount()).e());
                    R.presentFragment(new ku1(bundle));
                    return;
                }
                return;
            case 16:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putLong("user_id", yhf.h(R2.getCurrentAccount()).e());
                    bundle2.putInt("chatMode", 1);
                    R2.presentFragment(new ku1(bundle2));
                    return;
                }
                return;
            case 17:
                w59.b(true);
                return;
            case 18:
                jq7 e4 = jq7.e();
                Boolean bool = Boolean.TRUE;
                e4.k(jq7.w4, Boolean.FALSE, bool, bool);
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
                jq7.e().k(jq7.m1, 512);
                return;
            case 23:
                PhotoViewer.s0().A(false, false);
                return;
            case 24:
                PhotoViewer.s0().A(false, false);
                return;
            case 25:
                break;
            case 26:
                return;
            case 27:
                zza.z0();
                return;
            case 28:
                return;
            default:
                ym3[] ym3VarArr = DictationAsr.a;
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
            if (yhf.h(i).o()) {
                ConnectionsManager.getInstance(i).resumeNetworkMaybe();
                Utilities.e.b(new au2(wu2.r(i), b));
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
