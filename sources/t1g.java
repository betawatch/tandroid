// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t1g {
    public int[] A;
    public int[] B;
    public boolean C;
    public boolean D;
    public int E;
    Path F;
    public Bitmap G;
    public byte H;
    public long I;
    public long J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public float U;
    public float V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final String a;
    public float a0;
    public bvd b;
    public float b0;
    public final vm c;
    public float c0;
    public final ImageReceiver d;
    public final /* synthetic */ u1g d0;
    public final s1g e;
    public final s1g f;
    public final s1g g;
    public final s1g h;
    public final s1g i;
    public final s1g j;
    public final s1g k;
    public final s1g l;
    public final s1g m;
    public final s1g n;
    public final s1g o;
    public final s1g p;
    public final s1g q;
    public final s1g r;
    public final s1g[] s;
    public final qwc t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public t1g(u1g u1gVar, bvd bvdVar) {
        e eVar = u1gVar.a;
        this.d0 = u1gVar;
        this.c = new vm(this, u1gVar, (byte) 8);
        this.d = new ImageReceiver(u1gVar.Q);
        s1g s1gVar = new s1g(0.0f, 900.0f, 0.86f);
        this.e = s1gVar;
        s1g s1gVar2 = new s1g(0.0f, 900.0f, 0.86f);
        this.f = s1gVar2;
        s1g s1gVar3 = new s1g(1.0f, 420.0f, 0.78f);
        this.g = s1gVar3;
        s1g s1gVar4 = new s1g(1.0f, 700.0f, 0.9f);
        this.h = s1gVar4;
        s1g s1gVar5 = new s1g(0.0f, 700.0f, 0.9f);
        this.i = s1gVar5;
        s1g s1gVar6 = new s1g(0.0f, 380.0f, 0.82f);
        this.j = s1gVar6;
        s1g s1gVar7 = new s1g(0.0f, 30.0f, 1.0f);
        this.k = s1gVar7;
        s1g s1gVar8 = new s1g(0.0f, 520.0f, 0.62f);
        this.l = s1gVar8;
        s1g s1gVar9 = new s1g(0.0f, 300.0f, 1.0f);
        this.m = s1gVar9;
        s1g s1gVar10 = new s1g(0.0f, 150.0f, 0.82f);
        this.n = s1gVar10;
        s1g s1gVar11 = new s1g(0.0f, 150.0f, 0.82f);
        this.o = s1gVar11;
        s1g s1gVar12 = new s1g(0.0f, 240.0f, 1.0f);
        this.p = s1gVar12;
        s1g s1gVar13 = new s1g(0.0f, 700.0f, 1.0f);
        this.q = s1gVar13;
        s1g s1gVar14 = new s1g(1.0f, 260.0f, 1.0f);
        this.r = s1gVar14;
        byte b = 6;
        this.s = new s1g[]{s1gVar, s1gVar2, s1gVar3, s1gVar4, s1gVar5, s1gVar6, s1gVar7, s1gVar8, s1gVar9, s1gVar10, s1gVar11, s1gVar12, s1gVar13, s1gVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = bvdVar;
        this.a = bvdVar.address;
        ArrayList<ewc> arrayList = bvdVar.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            ewc ewcVar = arrayList.get(i);
            i++;
            ewc ewcVar2 = ewcVar;
            if (ewcVar2 instanceof qwc) {
                this.t = (qwc) ewcVar2;
            }
            if (ewcVar2 instanceof wwc) {
                this.d.b0(vo5.b(((wwc) ewcVar2).document), "60_60_firstframe", null, null, bvdVar.gift, 1);
            }
        }
        epf epfVar = new epf(this, b);
        vm vmVar = this.c;
        vmVar.k1 = epfVar;
        this.d.k1 = epfVar;
        vmVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        vm vmVar2 = this.c;
        vmVar2.y0 = false;
        vmVar2.L(1);
        this.c.b0(vo5.b(vci.b(bvdVar.gift)), "120_120_nolimit", null, null, bvdVar.gift, 1);
        if (u1gVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        u1g u1gVar = this.d0;
        RectF rectF = u1gVar.I;
        vm vmVar = this.c;
        Bitmap m = vmVar.m();
        if (m == null || m.isRecycled()) {
            return this.u;
        }
        n39 x = vmVar.x();
        int i = x == null ? 0 : x.e0;
        Bitmap bitmap = this.v;
        if (bitmap != null && this.G == m && this.E == i) {
            return this.u;
        }
        this.G = m;
        this.E = i;
        if (bitmap == null) {
            this.v = Bitmap.createBitmap(jq7.K4, jq7.K4, Bitmap.Config.ARGB_8888);
            this.x = new Canvas(this.v);
        }
        this.v.eraseColor(0);
        rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
        this.x.drawBitmap(m, (Rect) null, rectF, u1gVar.H);
        if (this.C) {
            this.D = true;
        } else {
            c();
        }
        return this.u;
    }

    public final boolean b() {
        byte b = this.H;
        return b == 2 || b == 1;
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [int[], java.io.Serializable] */
    public final void c() {
        int[] iArr;
        int[] iArr2 = this.y;
        if (iArr2 == null) {
            int[] iArr3 = new int[82944];
            this.y = iArr3;
            this.z = new int[82944];
            this.A = new int[82944];
            lp3 lp3Var = s3g.a;
            this.B = new int[jq7.K4];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, jq7.K4, 0, 0, jq7.K4, jq7.K4);
        this.C = true;
        this.D = false;
        boolean z = this.w == null;
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        lp3 lp3Var2 = s3g.a;
        if (lp3Var2 == null) {
            lp3Var2 = new lp3("walletStickerOutline", true);
            s3g.a = lp3Var2;
        }
        lp3Var2.postRunnable(new d6a((Object) this, (Object) iArr4, (Object) iArr5, (Object) iArr6, (Serializable) r8, z, (byte) 15));
    }
}
