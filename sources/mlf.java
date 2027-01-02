// default package

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class mlf implements d5b, ccb, OnCompleteListener, ma9 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;
    public Object d;

    public mlf(String str, byte b) {
        this.a = b;
        switch (b) {
            case 14:
                mlf mlfVar = new mlf((byte) 13);
                this.c = mlfVar;
                this.d = mlfVar;
                this.b = str;
                break;
            case 18:
                mlf mlfVar2 = new mlf((byte) 15);
                this.c = mlfVar2;
                this.d = mlfVar2;
                this.b = str;
                break;
            case 23:
                mlf mlfVar3 = new mlf((byte) 17);
                this.c = mlfVar3;
                this.d = mlfVar3;
                this.b = str;
                break;
            default:
                slg slgVar = new slg();
                this.c = slgVar;
                this.d = slgVar;
                this.b = str;
                break;
        }
    }

    public static mlf b(View view) {
        return new mlf(view);
    }

    public static void f(Context context, xjf xjfVar, Runnable runnable) {
        mlf mlfVar = new mlf((byte) 5);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = md6.M0(2131743546, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        LinearLayout j = s98.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        fwe.X(textView, eve.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, f2i.t(-1, -2, 0, 24, 0, 24, 0));
        gg2 gg2Var = new gg2(1, null, context);
        mlfVar.b = gg2Var;
        gg2Var.getTextView().getLayoutParams().width = -1;
        ((gg2) mlfVar.b).getTextView().setTextSize(1, 14.0f);
        j.addView((gg2) mlfVar.b, f2i.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(pm.X2(md6.M0(2131752862, null)));
        ((gg2) mlfVar.b).e(pm.S2(md6.M0(2131752863, null), -1, 0, new wg1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(md6.M0(2131751694, null), new vf((byte) 1, xjfVar, zArr));
        alertDialog$Builder.g(md6.M0(2131752532, null), new o4g());
        mlfVar.c = bfVar;
        bfVar.show();
        TextView textView2 = (TextView) ((bf) mlfVar.c).d(-1);
        mlfVar.d = textView2;
        textView2.setEnabled(false);
        ((TextView) mlfVar.d).setAlpha(0.5f);
        ((gg2) mlfVar.b).setOnClickListener(new t4f(mlfVar, (byte) 11));
        ((gg2) mlfVar.b).setBackground(eve.d0(eve.v0(null, eve.c6, false), 7, -1));
        ((bf) mlfVar.c).setOnDismissListener(new rh(zArr, runnable));
    }

    @Override // ccb
    public final List Q(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                l8g l8gVar = (l8g) list.get(i);
                s33 s33Var = l8gVar.a;
                if (s33Var.e == -3.4028235E38f) {
                    arrayList2.add(l8gVar);
                } else {
                    arrayList.add(s33Var);
                }
            }
        }
        Collections.sort(arrayList2, new l5g((byte) 2));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            s33 s33Var2 = ((l8g) arrayList2.get(i3)).a;
            arrayList.add(new s33(s33Var2.a, s33Var2.b, s33Var2.c, s33Var2.d, (-1) - i3, 1, s33Var2.g, s33Var2.h, s33Var2.i, s33Var2.n, s33Var2.o, s33Var2.j, s33Var2.k, s33Var2.l, s33Var2.m, s33Var2.p, s33Var2.q, s33Var2.r));
        }
        return arrayList;
    }

    @Override // ccb
    public final int T() {
        return ((long[]) this.d).length;
    }

    @Override // ccb
    public final int a(long j) {
        long[] jArr = (long[]) this.d;
        int b = ojf.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override // ma9
    public final void accept(Object obj, Object obj2) {
        isg isgVar = (isg) this.b;
        String str = (String) this.c;
        o36 o36Var = (o36) this.d;
        jui juiVar = (jui) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        c7i.j("Not connected to device", isgVar.G == 2);
        jkg jkgVar = (jkg) juiVar.k();
        Parcel R = jkgVar.R();
        R.writeString(str);
        rtg.c(R, o36Var);
        jkgVar.W(R, 13);
        synchronized (isgVar.s) {
            if (isgVar.p != null) {
                isgVar.i(2477);
            }
            isgVar.p = taskCompletionSource;
        }
    }

    @Override // d5b
    public final void c(ArrayList arrayList) {
        cof cofVar = (cof) this.d;
        if (cofVar.b == ((j5b) this.c)) {
            cofVar.g = arrayList;
        }
    }

    public final void d(v35 v35Var) {
        try {
            n9i n9iVar = (n9i) this.c;
            hig higVar = new hig(v35Var);
            Parcel R = n9iVar.R();
            aug.c(R, higVar);
            n9iVar.V(R, 9);
        } catch (RemoteException e) {
            tag.k(e);
        }
    }

    public final jqf e(xh2 xh2Var, String str) {
        boolean isInstance;
        jqf B;
        nqf nqfVar = (nqf) this.c;
        qqf qqfVar = (qqf) this.b;
        qqfVar.getClass();
        LinkedHashMap linkedHashMap = qqfVar.a;
        jqf jqfVar = (jqf) linkedHashMap.get(str);
        Class cls = xh2Var.a;
        cls.getClass();
        Map map = xh2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = oef.g(num.intValue(), jqfVar);
        } else {
            if (cls.isPrimitive()) {
                cls = u1i.a(m99.a(cls));
            }
            isInstance = cls.isInstance(jqfVar);
        }
        if (isInstance) {
            if (nqfVar instanceof qt9) {
                qt9 qt9Var = (qt9) nqfVar;
                jqfVar.getClass();
                j46 j46Var = qt9Var.d;
                if (j46Var != null) {
                    cq cqVar = qt9Var.e;
                    cqVar.getClass();
                    o2i.a(jqfVar, cqVar, j46Var);
                }
            }
            jqfVar.getClass();
            return jqfVar;
        }
        qk7 qk7Var = new qk7((i13) this.d);
        ((LinkedHashMap) qk7Var.a).put(qii.e, str);
        try {
            B = nqfVar.B(xh2Var, qk7Var);
        } catch (Error unused) {
            B = nqfVar.B(xh2Var, g13.b);
        }
        B.getClass();
        jqf jqfVar2 = (jqf) linkedHashMap.put(str, B);
        if (jqfVar2 != null) {
            jqfVar2.a();
        }
        return B;
    }

    public final void g(int i, String str, String str2) {
        ((HashMap) this.b).put(str, str2);
        ((HashMap) this.c).put(str2, str);
        ((HashMap) this.d).put(str, Integer.valueOf(i));
    }

    public final void h(Object obj, String str) {
        mlf mlfVar = new mlf((byte) 13);
        ((mlf) this.d).d = mlfVar;
        this.d = mlfVar;
        mlfVar.c = obj;
        mlfVar.b = str;
    }

    @Override // d5b
    public final void i(long j, long j2, boolean z) {
        ((cd1) this.b).f(j, j2, z);
    }

    @Override // d5b
    public final void m() {
        cof cofVar = (cof) this.d;
        if (cofVar.b != ((j5b) this.c)) {
            return;
        }
        cofVar.m();
        cofVar.a.a();
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final /* synthetic */ void onComplete(Task task) {
        sp9 sp9Var = (sp9) this.b;
        String str = (String) this.c;
        ScheduledFuture scheduledFuture = (ScheduledFuture) this.d;
        cka ckaVar = sp9Var.a;
        synchronized (ckaVar) {
            ckaVar.remove(str);
        }
        scheduledFuture.cancel(false);
    }

    public final String toString() {
        String str = "";
        switch (this.a) {
            case 11:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.b);
                sb.append('{');
                slg slgVar = (slg) this.c;
                while (true) {
                    slgVar = (slg) slgVar.b;
                    if (slgVar == null) {
                        sb.append('}');
                        return sb.toString();
                    }
                    Object obj = slgVar.a;
                    sb.append(str);
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        sb.append((CharSequence) Arrays.deepToString(new Object[]{obj}), 1, r1.length() - 1);
                    }
                    str = ", ";
                }
                break;
            case 14:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                mlf mlfVar = (mlf) ((mlf) this.c).d;
                while (mlfVar != null) {
                    Object obj2 = mlfVar.c;
                    sb2.append(str);
                    String str2 = (String) mlfVar.b;
                    if (str2 != null) {
                        sb2.append(str2);
                        sb2.append('=');
                    }
                    if (obj2 == null || !obj2.getClass().isArray()) {
                        sb2.append(obj2);
                    } else {
                        sb2.append((CharSequence) Arrays.deepToString(new Object[]{obj2}), 1, r5.length() - 1);
                    }
                    mlfVar = (mlf) mlfVar.d;
                    str = ", ";
                }
                sb2.append('}');
                return sb2.toString();
            case 18:
                StringBuilder sb3 = new StringBuilder(32);
                sb3.append((String) this.b);
                sb3.append('{');
                mlf mlfVar2 = (mlf) ((mlf) this.c).d;
                while (mlfVar2 != null) {
                    Object obj3 = mlfVar2.c;
                    sb3.append(str);
                    String str3 = (String) mlfVar2.b;
                    if (str3 != null) {
                        sb3.append(str3);
                        sb3.append('=');
                    }
                    if (obj3 == null || !obj3.getClass().isArray()) {
                        sb3.append(obj3);
                    } else {
                        sb3.append((CharSequence) Arrays.deepToString(new Object[]{obj3}), 1, r5.length() - 1);
                    }
                    mlfVar2 = (mlf) mlfVar2.d;
                    str = ", ";
                }
                sb3.append('}');
                return sb3.toString();
            case 23:
                StringBuilder sb4 = new StringBuilder(32);
                sb4.append((String) this.b);
                sb4.append('{');
                mlf mlfVar3 = (mlf) ((mlf) this.c).d;
                while (mlfVar3 != null) {
                    Object obj4 = mlfVar3.c;
                    sb4.append(str);
                    String str4 = (String) mlfVar3.b;
                    if (str4 != null) {
                        sb4.append(str4);
                        sb4.append('=');
                    }
                    if (obj4 == null || !obj4.getClass().isArray()) {
                        sb4.append(obj4);
                    } else {
                        sb4.append((CharSequence) Arrays.deepToString(new Object[]{obj4}), 1, r5.length() - 1);
                    }
                    mlfVar3 = (mlf) mlfVar3.d;
                    str = ", ";
                }
                sb4.append('}');
                return sb4.toString();
            default:
                return super.toString();
        }
    }

    @Override // ccb
    public final long v(int i) {
        long[] jArr = (long[]) this.d;
        d7i.f(i >= 0);
        d7i.f(i < jArr.length);
        return jArr[i];
    }

    public /* synthetic */ mlf(byte b, Object obj, Object obj2, String str) {
        this.a = b;
        this.b = obj;
        this.c = str;
        this.d = obj2;
    }

    public /* synthetic */ mlf(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public mlf() {
        this.a = (byte) 16;
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashMap();
    }

    public mlf(pa9 pa9Var) {
        this.a = (byte) 12;
        this.d = pa9Var;
        this.c = new AtomicLong((me1.b.nextLong() & 65535) * 10000);
    }

    public mlf(ey9 ey9Var, n9i n9iVar) {
        this.a = (byte) 8;
        this.c = n9iVar;
        c7i.h(ey9Var);
        this.b = ey9Var;
    }

    public /* synthetic */ mlf(byte b) {
        this.a = b;
    }

    public mlf(qqf qqfVar, nqf nqfVar, i13 i13Var) {
        this.a = (byte) 2;
        qqfVar.getClass();
        nqfVar.getClass();
        i13Var.getClass();
        this.b = qqfVar;
        this.c = nqfVar;
        this.d = i13Var;
    }

    public mlf(ArrayList arrayList) {
        this.a = (byte) 6;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            l8g l8gVar = (l8g) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = l8gVar.b;
            jArr[i2 + 1] = l8gVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public mlf(View view) {
        this.a = (byte) 0;
        this.d = view;
        llf llfVar = new llf(this, view);
        this.b = llfVar;
        view.addOnLayoutChangeListener(llfVar);
    }

    public mlf(View view, vrf vrfVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 3;
        ie ieVar = new ie(this, (byte) 22);
        this.d = view;
        this.b = vrfVar;
        view.addOnAttachStateChangeListener(ieVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.c) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.c).removeOnPreDrawListener(vrfVar);
            }
            this.c = null;
        }
        this.c = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(vrfVar);
        }
    }
}
