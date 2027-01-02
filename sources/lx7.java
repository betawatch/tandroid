// default package

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class lx7 {
    public static final a94[] a = new a94[0];
    public static final a94 b;
    public static final a94 c;
    public static final img d;

    static {
        a94 a94Var = new a94("vision.barcode", 1L);
        a94 a94Var2 = new a94("vision.custom.ica", 1L);
        a94 a94Var3 = new a94("vision.face", 1L);
        a94 a94Var4 = new a94("vision.ica", 1L);
        a94 a94Var5 = new a94("vision.ocr", 1L);
        a94 a94Var6 = new a94("mlkit.langid", 1L);
        b = a94Var6;
        a94 a94Var7 = new a94("mlkit.nlclassifier", 1L);
        a94 a94Var8 = new a94("tflite_dynamite", 1L);
        a94 a94Var9 = new a94("mlkit.barcode.ui", 1L);
        a94 a94Var10 = new a94("mlkit.smartreply", 1L);
        c = new a94("mlkit.segmentation.subject", 1L);
        yq yqVar = new yq((byte) 24);
        yqVar.X("barcode", a94Var);
        yqVar.X("custom_ica", a94Var2);
        yqVar.X("face", a94Var3);
        yqVar.X("ica", a94Var4);
        yqVar.X("ocr", a94Var5);
        yqVar.X("langid", a94Var6);
        yqVar.X("nlclassifier", a94Var7);
        yqVar.X("tflite_dynamite", a94Var8);
        yqVar.X("barcode_ui", a94Var9);
        yqVar.X("smart_reply", a94Var10);
        hkg hkgVar = (hkg) yqVar.d;
        if (hkgVar != null) {
            throw hkgVar.a();
        }
        img c2 = img.c(yqVar.b, (Object[]) yqVar.c, yqVar);
        hkg hkgVar2 = (hkg) yqVar.d;
        if (hkgVar2 != null) {
            throw hkgVar2.a();
        }
        d = c2;
        yq yqVar2 = new yq((byte) 24);
        yqVar2.X("com.google.android.gms.vision.barcode", a94Var);
        yqVar2.X("com.google.android.gms.vision.custom.ica", a94Var2);
        yqVar2.X("com.google.android.gms.vision.face", a94Var3);
        yqVar2.X("com.google.android.gms.vision.ica", a94Var4);
        yqVar2.X("com.google.android.gms.vision.ocr", a94Var5);
        yqVar2.X("com.google.android.gms.mlkit.langid", a94Var6);
        yqVar2.X("com.google.android.gms.mlkit.nlclassifier", a94Var7);
        yqVar2.X("com.google.android.gms.tflite_dynamite", a94Var8);
        yqVar2.X("com.google.android.gms.mlkit_smartreply", a94Var10);
        hkg hkgVar3 = (hkg) yqVar2.d;
        if (hkgVar3 != null) {
            throw hkgVar3.a();
        }
        img.c(yqVar2.b, (Object[]) yqVar2.c, yqVar2);
        hkg hkgVar4 = (hkg) yqVar2.d;
        if (hkgVar4 != null) {
            throw hkgVar4.a();
        }
    }

    public static void a(Context context) {
        pjg pjgVar = dkg.n;
        Object[] objArr = {"ica"};
        mhi.a(1, objArr);
        nlg nlgVar = new nlg(1, objArr);
        f35.b.getClass();
        if (y35.a(context) < 221500000) {
            Intent intent = new Intent();
            intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
            intent.setAction("com.google.android.gms.vision.DEPENDENCY");
            intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", nlgVar));
            intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
            context.sendBroadcast(intent);
            return;
        }
        int i = nlgVar.s;
        a94[] a94VarArr = new a94[i];
        for (int i2 = 0; i2 < i; i2++) {
            a94 a94Var = (a94) d.get(nlgVar.get(i2));
            c7i.h(a94Var);
            a94VarArr[i2] = a94Var;
        }
        b(context, a94VarArr);
    }

    public static void b(Context context, a94[] a94VarArr) {
        Task e;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new fii(a94VarArr, (byte) 0));
        c7i.a("APIs must not be empty.", !arrayList.isEmpty());
        mb4 mb4Var = new mb4(context, mb4.p, lp.g, c35.c);
        tp b2 = tp.b(arrayList, true);
        if (b2.a.isEmpty()) {
            e = Tasks.forResult(new vh7(0, false));
        } else {
            bre b3 = cre.b();
            b3.c = new a94[]{prg.a};
            b3.b = true;
            b3.d = (char) 27304;
            b3.a = new lq8(mb4Var, b2, (byte) 27);
            e = mb4Var.e(0, b3.a());
        }
        e.addOnFailureListener(new oqf((byte) 5));
    }
}
