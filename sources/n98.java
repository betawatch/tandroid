// default package

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class n98 {
    public static final hg4[] a = new hg4[0];
    public static final hg4 b;
    public static final hg4 c;
    public static final hjf d;

    static {
        hg4 hg4Var = new hg4("vision.barcode", 1L);
        hg4 hg4Var2 = new hg4("vision.custom.ica", 1L);
        hg4 hg4Var3 = new hg4("vision.face", 1L);
        hg4 hg4Var4 = new hg4("vision.ica", 1L);
        hg4 hg4Var5 = new hg4("vision.ocr", 1L);
        hg4 hg4Var6 = new hg4("mlkit.langid", 1L);
        b = hg4Var6;
        hg4 hg4Var7 = new hg4("mlkit.nlclassifier", 1L);
        hg4 hg4Var8 = new hg4("tflite_dynamite", 1L);
        hg4 hg4Var9 = new hg4("mlkit.barcode.ui", 1L);
        hg4 hg4Var10 = new hg4("mlkit.smartreply", 1L);
        c = new hg4("mlkit.segmentation.subject", 1L);
        jr jrVar = new jr((byte) 19);
        jrVar.D("barcode", hg4Var);
        jrVar.D("custom_ica", hg4Var2);
        jrVar.D("face", hg4Var3);
        jrVar.D("ica", hg4Var4);
        jrVar.D("ocr", hg4Var5);
        jrVar.D("langid", hg4Var6);
        jrVar.D("nlclassifier", hg4Var7);
        jrVar.D("tflite_dynamite", hg4Var8);
        jrVar.D("barcode_ui", hg4Var9);
        jrVar.D("smart_reply", hg4Var10);
        ihf ihfVar = (ihf) jrVar.d;
        if (ihfVar != null) {
            throw ihfVar.a();
        }
        hjf c2 = hjf.c(jrVar.b, (Object[]) jrVar.c, jrVar);
        ihf ihfVar2 = (ihf) jrVar.d;
        if (ihfVar2 != null) {
            throw ihfVar2.a();
        }
        d = c2;
        jr jrVar2 = new jr((byte) 19);
        jrVar2.D("com.google.android.gms.vision.barcode", hg4Var);
        jrVar2.D("com.google.android.gms.vision.custom.ica", hg4Var2);
        jrVar2.D("com.google.android.gms.vision.face", hg4Var3);
        jrVar2.D("com.google.android.gms.vision.ica", hg4Var4);
        jrVar2.D("com.google.android.gms.vision.ocr", hg4Var5);
        jrVar2.D("com.google.android.gms.mlkit.langid", hg4Var6);
        jrVar2.D("com.google.android.gms.mlkit.nlclassifier", hg4Var7);
        jrVar2.D("com.google.android.gms.tflite_dynamite", hg4Var8);
        jrVar2.D("com.google.android.gms.mlkit_smartreply", hg4Var10);
        ihf ihfVar3 = (ihf) jrVar2.d;
        if (ihfVar3 != null) {
            throw ihfVar3.a();
        }
        hjf.c(jrVar2.b, (Object[]) jrVar2.c, jrVar2);
        ihf ihfVar4 = (ihf) jrVar2.d;
        if (ihfVar4 != null) {
            throw ihfVar4.a();
        }
    }

    public static void a(Context context) {
        qgf qgfVar = ehf.n;
        Object[] objArr = {"ica"};
        cbh.a(1, objArr);
        oif oifVar = new oif(1, objArr);
        wb5.b.getClass();
        if (qc5.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", oifVar));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        int i = oifVar.s;
        hg4[] hg4VarArr = new hg4[i];
        for (int i2 = 0; i2 < i; i2++) {
            hg4 hg4Var = (hg4) d.get(oifVar.get(i2));
            t2h.h(hg4Var);
            hg4VarArr[i2] = hg4Var;
        }
        b(context, hg4VarArr);
    }

    public static void b(Context context, hg4[] hg4VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ifh(hg4VarArr, (byte) 0));
        t2h.a("APIs must not be empty.", !arrayList.isEmpty());
        zi4 zi4Var = new zi4(context, zi4.p, wp.g, tb5.c);
        eq b2 = eq.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new au7(0, false));
        } else {
            bmd b3 = cmd.b();
            b3.c = new hg4[]{qof.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new y4b(zi4Var, b2, (byte) 12);
            e = zi4Var.e(0, b3.a());
        }
        e.addOnFailureListener(new mme((byte) 5));
    }
}
