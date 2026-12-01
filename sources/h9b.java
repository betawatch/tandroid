// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h9b implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        qec qecVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                u9b u9bVar = (u9b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                u9bVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = nv6.b0(u9bVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(dgc.t0).sendRequest(tL_stickers_renameStickerSet, new ih1((vhc) obj2, b2));
                break;
            case 1:
                tdb tdbVar = (tdb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (tdbVar.Y1 || tdbVar.X1 != null) {
                    TLRPC.WebPage webPage = tdbVar.X1;
                    ndb ndbVar = new ndb(tdbVar, (byte) 0);
                    int i = rdb.b;
                    hdc L = hdc.L(rdb.class);
                    L.H = webPage;
                    L.E = ndbVar;
                    arrayList.add(L);
                }
                arrayList.add(hdc.k(tdbVar.P1));
                arrayList.add(hdc.C(1, null));
                hdc i2 = hdc.i(2, ue6.M0(2131744281, null));
                i2.M(tdbVar.d2);
                arrayList.add(i2);
                if (tdbVar.d2) {
                    arrayList.add(hdc.k(tdbVar.Q1));
                }
                arrayList.add(hdc.C(3, null));
                arrayList.add(hdc.k(tdbVar.R1));
                break;
            case 2:
                vgb vgbVar = (vgb) obj3;
                Float f = (Float) obj2;
                long duration = vgbVar.Y0.getDuration() < 100 ? vgbVar.L1.h0 : vgbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                ddb ddbVar = vgbVar.L1;
                float f2 = ddbVar.a0;
                float f3 = ddbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                kgb kgbVar = vgbVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                vgbVar.N1 = j2;
                kgbVar.m(j2);
                zfb zfbVar = vgbVar.w1;
                if (zfbVar != null) {
                    zfbVar.setCoverTime(vgbVar.N1);
                }
                ddb ddbVar2 = vgbVar.L1;
                if (ddbVar2 != null && ddbVar2.g) {
                    ddbVar2.j = true;
                    break;
                }
                break;
            case 3:
                ((ekb) obj3).Z((ArrayList) obj, (qec) obj2);
                break;
            case 4:
                ((wmb) obj3).D0((ArrayList) obj, (qec) obj2);
                break;
            case 5:
                vmb vmbVar = (vmb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(hdc.k(vmbVar.P1));
                arrayList2.add(hdc.k(vmbVar.Q1));
                break;
            case 6:
                ((ixb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 7:
                ((ayb) obj3).Z((ArrayList) obj, (qec) obj2);
                break;
            case 8:
                qyb qybVar = (qyb) obj3;
                c25 c25Var = qybVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                qybVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                qybVar.w = paint;
                Bitmap bitmap2 = qybVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                qybVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, etb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, etb.I.o() ? -0.02f : -0.04f);
                qybVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                qybVar.x = new Matrix();
                c25Var.a(bitmap);
                fl0.d(c25Var, qybVar.b);
                qybVar.G.d();
                break;
            case 9:
                w8c w8cVar = (w8c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                g8c g8cVar = w8cVar.u1;
                v8c v8cVar = w8cVar.D1;
                if (str2 == null) {
                    if (!w8cVar.I) {
                        if (!w8cVar.K1) {
                            psb.y(null, bool.booleanValue() ? 2131743592 : 2131743591, new p31((FrameLayout) w8cVar.b, w8cVar.H0), null);
                            r8c r8cVar = w8cVar.s1.e;
                            String str3 = w8cVar.r1;
                            w8cVar.q1 = str3;
                            r8cVar.setText(w8c.E0(str3, null, null));
                            v8cVar.D(g8cVar);
                            break;
                        } else {
                            w8cVar.dismiss();
                            or7.e().k(or7.S4, 1, ue6.M0(bool.booleanValue() ? 2131743592 : 2131743591, null));
                            break;
                        }
                    }
                } else {
                    w8cVar.K1 = false;
                    w8cVar.v1.setText(w8cVar.H0(str2));
                    v8cVar.D(g8cVar);
                    break;
                }
                break;
            case 10:
                ((sec) obj3).Z((ArrayList) obj, (qec) obj2);
                break;
            case 11:
                dwc dwcVar = (dwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    dwcVar.a1 = true;
                    dwcVar.b1 = password.has_password;
                    va vaVar = dwcVar.a;
                    if (vaVar != null && (qecVar = vaVar.g3) != null) {
                        qecVar.O(true);
                        break;
                    }
                }
                break;
            case 12:
                tuc tucVar = (tuc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    tucVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        y01.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    tucVar.a(str);
                    break;
                }
                break;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                ((xzc) obj3).h = false;
                break;
            default:
                ((en3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
