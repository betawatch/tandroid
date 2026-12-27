// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class fye {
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
    public TL_wallet.nftItem b;
    public float b0;
    public final gn c;
    public float c0;
    public final ImageReceiver d;
    public final /* synthetic */ gye d0;
    public final dye e;
    public final dye f;
    public final dye g;
    public final dye h;
    public final dye i;
    public final dye j;
    public final dye k;
    public final dye l;
    public final dye m;
    public final dye n;
    public final dye o;
    public final dye p;
    public final dye q;
    public final dye r;
    public final dye[] s;
    public final TL_stars.starGiftAttributeBackdrop t;
    public Bitmap u;
    public Bitmap v;
    public Bitmap w;
    public Canvas x;
    public int[] y;
    public int[] z;

    public fye(gye gyeVar, TL_wallet.nftItem nftitem) {
        e eVar = gyeVar.a;
        this.d0 = gyeVar;
        this.c = new gn(this, gyeVar, (byte) 6);
        this.d = new ImageReceiver(gyeVar.Q);
        dye dyeVar = new dye(0.0f, 900.0f, 0.86f);
        this.e = dyeVar;
        dye dyeVar2 = new dye(0.0f, 900.0f, 0.86f);
        this.f = dyeVar2;
        dye dyeVar3 = new dye(1.0f, 420.0f, 0.78f);
        this.g = dyeVar3;
        dye dyeVar4 = new dye(1.0f, 700.0f, 0.9f);
        this.h = dyeVar4;
        dye dyeVar5 = new dye(0.0f, 700.0f, 0.9f);
        this.i = dyeVar5;
        dye dyeVar6 = new dye(0.0f, 380.0f, 0.82f);
        this.j = dyeVar6;
        dye dyeVar7 = new dye(0.0f, 30.0f, 1.0f);
        this.k = dyeVar7;
        dye dyeVar8 = new dye(0.0f, 520.0f, 0.62f);
        this.l = dyeVar8;
        dye dyeVar9 = new dye(0.0f, 300.0f, 1.0f);
        this.m = dyeVar9;
        dye dyeVar10 = new dye(0.0f, 150.0f, 0.82f);
        this.n = dyeVar10;
        dye dyeVar11 = new dye(0.0f, 150.0f, 0.82f);
        this.o = dyeVar11;
        dye dyeVar12 = new dye(0.0f, 240.0f, 1.0f);
        this.p = dyeVar12;
        dye dyeVar13 = new dye(0.0f, 700.0f, 1.0f);
        this.q = dyeVar13;
        dye dyeVar14 = new dye(1.0f, 260.0f, 1.0f);
        this.r = dyeVar14;
        byte b = 0;
        this.s = new dye[]{dyeVar, dyeVar2, dyeVar3, dyeVar4, dyeVar5, dyeVar6, dyeVar7, dyeVar8, dyeVar9, dyeVar10, dyeVar11, dyeVar12, dyeVar13, dyeVar14};
        this.E = -2;
        this.V = 1.0f;
        this.c0 = 1.0f;
        this.b = nftitem;
        this.a = nftitem.address;
        ArrayList<TL_stars.StarGiftAttribute> arrayList = nftitem.gift.attributes;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            TL_stars.StarGiftAttribute starGiftAttribute = arrayList.get(i);
            i++;
            TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeBackdrop) {
                this.t = (TL_stars.starGiftAttributeBackdrop) starGiftAttribute2;
            }
            if (starGiftAttribute2 instanceof TL_stars.starGiftAttributePattern) {
                this.d.c0(mz5.b(((TL_stars.starGiftAttributePattern) starGiftAttribute2).document), "60_60_firstframe", null, null, nftitem.gift, 1);
            }
        }
        eye eyeVar = new eye(this, b);
        gn gnVar = this.c;
        gnVar.k1 = eyeVar;
        this.d.k1 = eyeVar;
        gnVar.d = eVar.getCurrentAccount();
        this.d.d = eVar.getCurrentAccount();
        gn gnVar2 = this.c;
        gnVar2.y0 = false;
        gnVar2.L(1);
        this.c.c0(mz5.b(nftitem.gift.getDocument()), "120_120_nolimit", null, null, nftitem.gift, 1);
        if (gyeVar.isAttachedToWindow()) {
            this.c.H();
            this.d.H();
        }
    }

    public final Bitmap a() {
        gye gyeVar = this.d0;
        RectF rectF = gyeVar.I;
        gn gnVar = this.c;
        Bitmap m = gnVar.m();
        if (m == null || m.isRecycled()) {
            return this.u;
        }
        qi9 x = gnVar.x();
        int i = x == null ? 0 : x.e0;
        Bitmap bitmap = this.v;
        if (bitmap != null && this.G == m && this.E == i) {
            return this.u;
        }
        this.G = m;
        this.E = i;
        if (bitmap == null) {
            this.v = Bitmap.createBitmap(q28.K4, q28.K4, Bitmap.Config.ARGB_8888);
            this.x = new Canvas(this.v);
        }
        this.v.eraseColor(0);
        rectF.set(10.0f, 10.0f, 278.0f, 278.0f);
        this.x.drawBitmap(m, (Rect) null, rectF, gyeVar.H);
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
            jv3 jv3Var = g0f.a;
            this.B = new int[q28.K4];
            iArr = iArr3;
        } else {
            iArr = iArr2;
        }
        this.v.getPixels(iArr, 0, q28.K4, 0, 0, q28.K4, q28.K4);
        this.C = true;
        this.D = false;
        boolean z = this.w == null;
        int[] iArr4 = this.y;
        int[] iArr5 = this.z;
        int[] iArr6 = this.A;
        ?? r8 = this.B;
        jv3 jv3Var2 = g0f.a;
        if (jv3Var2 == null) {
            jv3Var2 = new jv3("walletStickerOutline", true);
            g0f.a = jv3Var2;
        }
        jv3Var2.postRunnable(new sna((Object) this, (Object) iArr4, (Object) iArr5, (Object) iArr6, (Serializable) r8, z, (byte) 15));
    }
}
