// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oj3 implements ib9, vv3, yk5, v19, to4, bf9, ct5, w19, q88, hze, j49 {
    public final /* synthetic */ byte a;
    public Object b;
    public Object c;

    public oj3(byte b) {
        this.a = b;
        switch (b) {
            case 5:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                break;
            case 23:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
            default:
                int i = hs5.c;
                this.c = new vpa(-2);
                this.b = new tr5(4);
                break;
        }
    }

    public static oj3 m(int i, boolean z, byte[] bArr, byte[] bArr2) {
        oj3 oj3Var = new oj3((byte) 20, false);
        if (bArr == null || bArr.length == 0) {
            oj3Var.c = null;
            oj3Var.b = null;
            return oj3Var;
        }
        int i2 = z ? 8 : 0;
        if (i != 1) {
            if (i != 2) {
                return oj3Var;
            }
            SerializedData serializedData = new SerializedData();
            serializedData.writeBytes(bArr2, 0, 16);
            serializedData.writeBytes(bArr, i2, 36);
            byte[] p = Utilities.p(serializedData.toByteArray());
            serializedData.cleanup();
            SerializedData serializedData2 = new SerializedData();
            serializedData2.writeBytes(bArr, i2 + 40, 36);
            serializedData2.writeBytes(bArr2, 0, 16);
            byte[] p2 = Utilities.p(serializedData2.toByteArray());
            serializedData2.cleanup();
            SerializedData serializedData3 = new SerializedData();
            serializedData3.writeBytes(p, 0, 8);
            serializedData3.writeBytes(p2, 8, 16);
            serializedData3.writeBytes(p, 24, 8);
            oj3Var.b = serializedData3.toByteArray();
            serializedData3.cleanup();
            SerializedData serializedData4 = new SerializedData();
            serializedData4.writeBytes(p2, 0, 8);
            serializedData4.writeBytes(p, 8, 16);
            serializedData4.writeBytes(p2, 24, 8);
            oj3Var.c = serializedData4.toByteArray();
            serializedData4.cleanup();
            return oj3Var;
        }
        SerializedData serializedData5 = new SerializedData();
        serializedData5.writeBytes(bArr2);
        serializedData5.writeBytes(bArr, i2, 32);
        byte[] n = Utilities.n(serializedData5.toByteArray());
        serializedData5.cleanup();
        SerializedData serializedData6 = new SerializedData();
        serializedData6.writeBytes(bArr, i2 + 32, 16);
        serializedData6.writeBytes(bArr2);
        serializedData6.writeBytes(bArr, i2 + 48, 16);
        byte[] n2 = Utilities.n(serializedData6.toByteArray());
        serializedData6.cleanup();
        SerializedData serializedData7 = new SerializedData();
        serializedData7.writeBytes(bArr, i2 + 64, 32);
        serializedData7.writeBytes(bArr2);
        byte[] n3 = Utilities.n(serializedData7.toByteArray());
        serializedData7.cleanup();
        SerializedData serializedData8 = new SerializedData();
        serializedData8.writeBytes(bArr2);
        serializedData8.writeBytes(bArr, i2 + 96, 32);
        byte[] n4 = Utilities.n(serializedData8.toByteArray());
        serializedData8.cleanup();
        SerializedData serializedData9 = new SerializedData();
        serializedData9.writeBytes(n, 0, 8);
        serializedData9.writeBytes(n2, 8, 12);
        serializedData9.writeBytes(n3, 4, 12);
        oj3Var.b = serializedData9.toByteArray();
        serializedData9.cleanup();
        SerializedData serializedData10 = new SerializedData();
        serializedData10.writeBytes(n, 8, 12);
        serializedData10.writeBytes(n2, 0, 8);
        serializedData10.writeBytes(n3, 16, 4);
        serializedData10.writeBytes(n4, 0, 8);
        oj3Var.c = serializedData10.toByteArray();
        serializedData10.cleanup();
        return oj3Var;
    }

    public final void B(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeInt(i);
            xzhVar.V(R, 9);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // bf9
    public final void B1() {
        oh8 oh8Var = (oh8) this.c;
        oh8Var.j0.a.p();
        oh8Var.P0.setViewHidden(false);
    }

    @Override // bf9
    public final void C1() {
        oh8 oh8Var = (oh8) this.c;
        if (oh8Var.w0 != null) {
            oh8Var.n0(null, true);
        }
        oh8Var.P0.setViewHidden(true);
    }

    @Override // bf9
    public final void F() {
        wb wbVar = ((oh8) this.c).B0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override // bf9
    public final void L() {
        oh8 oh8Var = (oh8) this.c;
        if (oh8Var.O0) {
            oh8Var.O0 = false;
        } else {
            oh8Var.X0.b(1);
            oh8Var.s((c21) c21.a.get(0));
        }
    }

    @Override // q88
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        String str3;
        m mVar = (m) this.c;
        mVar.C0 = ancVar;
        mVar.A0 = str;
        mVar.Y0 = z;
        mVar.B0 = str2;
        mVar.N0 = f4cVar;
        cse[] cseVarArr = mVar.c0;
        cse cseVar = cseVarArr[0];
        if (cseVar != null) {
            cseVar.setVisibility(0);
            cse cseVar2 = cseVarArr[0];
            String str4 = mVar.B0;
            if (str4 == null || str4.length() <= 1) {
                str3 = mVar.B0;
            } else {
                str3 = mVar.B0.substring(0, 1).toUpperCase() + mVar.B0.substring(1);
            }
            cseVar2.b(R.drawable.msg_payment_card, str3, rf6.M0(2131746946, null), true);
            cse cseVar3 = cseVarArr[1];
            if (cseVar3 != null) {
                cseVar3.setVisibility(0);
            }
        }
        Runnable runnable = (Runnable) this.b;
        if (runnable != null) {
            runnable.run();
        }
        return false;
    }

    @Override // j49
    public final void T(l49 l49Var) {
        pm.F2(l49Var);
        ((Runnable) this.c).run();
    }

    @Override // yk5
    public final l48 a(uk5 uk5Var, qk5 qk5Var) {
        ((qci) this.b).getClass();
        return new nw3((Object) new xk5(uk5Var, qk5Var), this.c, (byte) 5);
    }

    @Override // j49
    public final void c(String str) {
        ((yjf) this.b).a(str);
    }

    @Override // ct5
    public final bt5 d(oj3 oj3Var) {
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) oj3Var.b;
        int size = arrayList2 != null ? arrayList2.size() : 0;
        if (size > 0) {
            ArrayList arrayList3 = new ArrayList(arrayList.size() + size);
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            arrayList = arrayList3;
        }
        return new mp6(oj3Var, (ArrayList) this.b, arrayList);
    }

    @Override // ib9
    public final boolean e(float f, float f2, int i, View view) {
        jl3 jl3Var = (jl3) this.c;
        if (view instanceof hh3) {
            hh3 hh3Var = (hh3) view;
            if (hh3Var.r2) {
                jl3Var.r5(hh3Var.getDialogId(), view);
                return true;
            }
        }
        yk3 yk3Var = jl3Var.D0;
        if (yk3Var != null && yk3Var.getVisibility() == 0 && jl3Var.D0.n) {
            return false;
        }
        return jl3Var.L4(view, i, f, ((il3) this.b).d);
    }

    @Override // yk5
    public final l48 f() {
        return new nw3((Object) ((qci) this.b).f(), this.c, (byte) 5);
    }

    @Override // ib9
    public final void g() {
        Point point = pm.q;
        if (point.x > point.y) {
            ((jl3) this.c).finishPreviewFragment();
        }
    }

    @Override // bf9
    public final boolean g0() {
        oh8 oh8Var = (oh8) this.c;
        boolean z = oh8Var.w0 == null;
        if (!z) {
            oh8Var.n0(null, true);
        }
        return z;
    }

    @Override // w19
    public final Object get() {
        switch (this.a) {
            case 8:
                Context context = (Context) ((v9) this.b).a;
                ux2 ux2Var = (ux2) ((v9) this.c).a;
                context.getClass();
                ux2Var.getClass();
                return ql4.a(yj2.d, new fx6((Object) new vx2((byte) 1), (byte) 19), arh.a(ux2Var), new pl4(context, (byte) 0));
            default:
                return new jj7((Context) ((xt5) this.b).a, (oh2) ((j23) this.c).get());
        }
    }

    @Override // ib9
    public final void h(float f) {
        Point point = pm.q;
        if (point.x > point.y) {
            ((jl3) this.c).movePreviewFragment(f);
        }
    }

    public final void j() {
        this.b = null;
        this.c = null;
    }

    public final byte[] k(l64 l64Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(l64Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(l64Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(l64Var.c);
            dataOutputStream.writeLong(l64Var.d);
            dataOutputStream.write(l64Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            une.c(e);
            return null;
        }
    }

    @Override // vv3
    public final void l() {
        ((nv3) this.c).b(((xv3) this.b).getText());
    }

    public final boolean n(k27 k27Var, String str) {
        int i = k27Var.b;
        Context context = (Context) this.b;
        return i < 0 ? context.getPackageManager().checkPermission(str, k27Var.a) == 0 : context.checkPermission(str, i, k27Var.c) == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005f  */
    @Override // to4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(uo4 uo4Var, hx2 hx2Var) {
        zo4 zo4Var;
        int i;
        Throwable th;
        ew9 ew9Var;
        oj3 oj3Var;
        to4 to4Var;
        byte b = this.a;
        fgf fgfVar = fgf.a;
        dy2 dy2Var = dy2.a;
        switch (b) {
            case 9:
                if (hx2Var instanceof zo4) {
                    zo4Var = (zo4) hx2Var;
                    int i2 = zo4Var.b;
                    if ((i2 & TLObject.FLAG_31) != 0) {
                        zo4Var.b = i2 - TLObject.FLAG_31;
                        Object obj = zo4Var.a;
                        i = zo4Var.b;
                        if (i != 0) {
                            x7i.b(obj);
                            ew9 ew9Var2 = new ew9(uo4Var, zo4Var.getContext());
                            try {
                                g83 g83Var = (g83) this.b;
                                try {
                                    zo4Var.d = this;
                                    zo4Var.e = uo4Var;
                                    zo4Var.f = ew9Var2;
                                    zo4Var.b = 1;
                                    if (g83Var.invoke(ew9Var2, zo4Var) != dy2Var) {
                                        oj3Var = this;
                                        ew9Var = ew9Var2;
                                    }
                                    return dy2Var;
                                } catch (Throwable th2) {
                                    th = th2;
                                    ew9Var = ew9Var2;
                                    ew9Var.releaseIntercepted();
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } else {
                            if (i != 1) {
                                if (i == 2) {
                                    x7i.b(obj);
                                    return fgfVar;
                                }
                                une.b("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            ew9Var = zo4Var.f;
                            uo4Var = zo4Var.e;
                            oj3Var = zo4Var.d;
                            try {
                                x7i.b(obj);
                            } catch (Throwable th4) {
                                th = th4;
                                ew9Var.releaseIntercepted();
                                throw th;
                            }
                        }
                        ew9Var.releaseIntercepted();
                        to4Var = (to4) oj3Var.c;
                        zo4Var.d = null;
                        zo4Var.e = null;
                        zo4Var.f = null;
                        zo4Var.b = 2;
                        if (to4Var.o(uo4Var, zo4Var) != dy2Var) {
                            return fgfVar;
                        }
                        return dy2Var;
                    }
                }
                zo4Var = new zo4(this, hx2Var);
                Object obj2 = zo4Var.a;
                i = zo4Var.b;
                if (i != 0) {
                }
                ew9Var.releaseIntercepted();
                to4Var = (to4) oj3Var.c;
                zo4Var.d = null;
                zo4Var.e = null;
                zo4Var.f = null;
                zo4Var.b = 2;
                if (to4Var.o(uo4Var, zo4Var) != dy2Var) {
                }
                return dy2Var;
            default:
                Object o = ((nw3) this.b).o(new fp4(new zc9(), uo4Var, (i83) this.c), hx2Var);
                return o == dy2Var ? o : fgfVar;
        }
    }

    public final void p(boolean z, boolean z2, float f) {
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b;
        sb8 sb8Var = (sb8) this.c;
        efb efbVar = sb8Var.e;
        efb.E1 = f;
        dfb dfbVar = efbVar.D0;
        if (dfbVar != null) {
            dfbVar.setSpeed(f);
        }
        xb8 xb8Var = sb8Var.x;
        int i = xb8.I3;
        xb8Var.a1(z);
        if (!z2 || actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack() == null) {
            return;
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().b(true);
    }

    public final void r(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable == null || !obj.equals(this.b)) {
            return;
        }
        this.c = null;
        runnable.run();
    }

    public final void s(String str, boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        w34 w34Var = (w34) this.c;
        int i = w34Var.g1;
        String o = zo6.o("gif_search_", str, "_");
        if (z && w34Var.p0.containsKey(o)) {
            return;
        }
        String str2 = str;
        tj1 tj1Var = new tj1((Object) this, (Object) str2, z, (Object) o, (byte) 5);
        if (z) {
            arrayList.add(o);
            wi7.c0(i).P(o, tj1Var);
            return;
        }
        gg7 w1 = gg7.w1(i);
        TLObject g2 = w1.g2(w1.u3);
        if (g2 instanceof s8d) {
            arrayList.add(o);
            sae saeVar = new sae();
            if (str2 == null) {
                str2 = "";
            }
            saeVar.query = str2;
            saeVar.bot = w1.u1((s8d) g2);
            saeVar.offset = "";
            saeVar.peer = new p4c();
            ConnectionsManager.getInstance(i).sendRequest(saeVar, tj1Var, 2);
        }
    }

    public final void t() {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            xzhVar.V(xzhVar.R(), 1);
            ((p55) this.c).c.remove(gi2Var);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // hze
    public final void w(boolean z, float f) {
        ke8 ke8Var = (ke8) this.b;
        ri8 ri8Var = (ri8) this.c;
        bof bofVar = ri8Var.d;
        if (bofVar != null) {
            float max = 2.8f / Math.max(60L, r1);
            long U = (long) ((((f / (1.0f - max)) * max) + f) * bofVar.U());
            ri8Var.e = U;
            ri8Var.d.p0(U, !z);
            if (z) {
                return;
            }
            pm.r(ke8Var);
            pm.i3(ke8Var, 120L);
        }
    }

    public final void x(int i) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeInt(i);
            xzhVar.V(R, 11);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void y(double d) {
        gi2 gi2Var = (gi2) this.b;
        gi2Var.getClass();
        try {
            xzh xzhVar = (xzh) gi2Var.a;
            Parcel R = xzhVar.R();
            R.writeDouble(d);
            xzhVar.V(R, 5);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    @Override // bf9
    public final void z() {
        ((ef8) this.b).run();
    }

    @Override // q88
    public final void Q() {
    }

    @Override // hze
    public final void n0() {
    }

    @Override // hze
    public final void v() {
    }

    @Override // hze
    public final void D(float f) {
    }

    @Override // hze
    public final void G(boolean z) {
    }

    @Override // q88
    public final void G0(fje fjeVar) {
    }

    @Override // hze
    public final void N(float f) {
    }

    @Override // hze
    public final void P(long j) {
    }

    @Override // hze
    public final void U(boolean z) {
    }

    @Override // q88
    public final void Y(led ledVar) {
    }

    @Override // hze
    public final void b(int i) {
    }

    @Override // hze
    public final void d0(float f) {
    }

    @Override // hze
    public final void f0(float f) {
    }

    @Override // hze
    public final void i(float f) {
    }

    @Override // hze
    public final void m0(float f) {
    }

    @Override // hze
    public final void q(float f) {
    }

    @Override // hze
    public final void s0(float f) {
    }

    @Override // hze
    public final void w0(long j) {
    }

    @Override // hze
    public final void J(float f, int i) {
    }

    @Override // hze
    public final void c0(float f, int i) {
    }

    @Override // hze
    public final void i0(float f, int i) {
    }

    @Override // hze
    public final void u(long j, boolean z) {
    }

    @Override // hze
    public final void u0(int i, long j) {
    }

    public /* synthetic */ oj3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ oj3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public oj3(byte[] bArr) {
        this.a = (byte) 18;
        this.b = bArr;
    }

    public oj3(ri8 ri8Var) {
        this.a = (byte) 27;
        this.c = ri8Var;
        this.b = new ke8(this, (byte) 14);
    }

    public oj3(Set set) {
        this.a = (byte) 2;
        a7i.q(!set.isEmpty());
        a7i.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", uw3.e.containsAll(set));
        this.c = hs5.q(set);
        this.b = new tr5(4);
    }

    public oj3(List list) {
        this.a = (byte) 2;
        int i = hs5.c;
        this.c = new vpa(-2);
        tr5 tr5Var = new tr5(4);
        tr5Var.d(list);
        this.b = tr5Var;
    }

    public /* synthetic */ oj3(byte b, boolean z) {
        this.a = b;
    }

    public oj3(e04 e04Var) {
        this.a = (byte) 3;
        this.c = e04Var;
    }

    public oj3(w34 w34Var) {
        this.a = (byte) 4;
        this.c = w34Var;
        this.b = new ArrayList();
    }
}
