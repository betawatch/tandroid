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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b8b implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b8b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        jdc jdcVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                p8b p8bVar = (p8b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                p8bVar.q1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = qu6.b0(p8bVar.M1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(wec.t0).sendRequest(tL_stickers_renameStickerSet, new wg1((ngc) obj2, b2));
                break;
            case 1:
                ocb ocbVar = (ocb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (ocbVar.c2 || ocbVar.b2 != null) {
                    TLRPC.WebPage webPage = ocbVar.b2;
                    jcb jcbVar = new jcb(ocbVar, (byte) 0);
                    int i = mcb.b;
                    acc K = acc.K(mcb.class);
                    K.H = webPage;
                    K.E = jcbVar;
                    arrayList.add(K);
                }
                arrayList.add(acc.k(ocbVar.T1));
                arrayList.add(acc.B(1, null));
                acc i2 = acc.i(2, xd6.M0(2131744283, null));
                i2.L(ocbVar.h2);
                arrayList.add(i2);
                if (ocbVar.h2) {
                    arrayList.add(acc.k(ocbVar.U1));
                }
                arrayList.add(acc.B(3, null));
                arrayList.add(acc.k(ocbVar.V1));
                break;
            case 2:
                qfb qfbVar = (qfb) obj3;
                Float f = (Float) obj2;
                long duration = qfbVar.Y0.getDuration() < 100 ? qfbVar.L1.h0 : qfbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                zbb zbbVar = qfbVar.L1;
                float f2 = zbbVar.a0;
                float f3 = zbbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                ffb ffbVar = qfbVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                qfbVar.N1 = j2;
                ffbVar.m(j2);
                ueb uebVar = qfbVar.w1;
                if (uebVar != null) {
                    uebVar.setCoverTime(qfbVar.N1);
                }
                zbb zbbVar2 = qfbVar.L1;
                if (zbbVar2 != null && zbbVar2.g) {
                    zbbVar2.j = true;
                    break;
                }
                break;
            case 3:
                ((yib) obj3).Y((ArrayList) obj, (jdc) obj2);
                break;
            case 4:
                ((qlb) obj3).C0((ArrayList) obj, (jdc) obj2);
                break;
            case 5:
                plb plbVar = (plb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(acc.k(plbVar.T1));
                arrayList2.add(acc.k(plbVar.U1));
                break;
            case 6:
                ((awb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 7:
                ((swb) obj3).Y((ArrayList) obj, (jdc) obj2);
                break;
            case 8:
                ixb ixbVar = (ixb) obj3;
                f15 f15Var = ixbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                ixbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                ixbVar.w = paint;
                Bitmap bitmap2 = ixbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                ixbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                hl.i(colorMatrix, xrb.I.o() ? 0.05f : 0.25f);
                hl.h(colorMatrix, xrb.I.o() ? -0.02f : -0.04f);
                ixbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                ixbVar.x = new Matrix();
                f15Var.a(bitmap);
                uk0.c(f15Var, ixbVar.b);
                ixbVar.G.d();
                break;
            case 9:
                p7c p7cVar = (p7c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                z6c z6cVar = p7cVar.y1;
                o7c o7cVar = p7cVar.H1;
                if (str2 == null) {
                    if (!p7cVar.J) {
                        if (!p7cVar.O1) {
                            irb.y(null, bool.booleanValue() ? 2131743594 : 2131743593, new e31((FrameLayout) p7cVar.b, p7cVar.J0), null);
                            k7c k7cVar = p7cVar.w1.e;
                            String str3 = p7cVar.v1;
                            p7cVar.u1 = str3;
                            k7cVar.setText(p7c.K0(str3, null, null));
                            o7cVar.D(z6cVar);
                            break;
                        } else {
                            p7cVar.dismiss();
                            lq7.e().k(lq7.S4, 1, xd6.M0(bool.booleanValue() ? 2131743594 : 2131743593, null));
                            break;
                        }
                    }
                } else {
                    p7cVar.O1 = false;
                    p7cVar.z1.setText(p7cVar.N0(str2));
                    o7cVar.D(z6cVar);
                    break;
                }
                break;
            case 10:
                ((ldc) obj3).Y((ArrayList) obj, (jdc) obj2);
                break;
            case 11:
                zuc zucVar = (zuc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    zucVar.a1 = true;
                    zucVar.b1 = password.has_password;
                    wa waVar = zucVar.a;
                    if (waVar != null && (jdcVar = waVar.g3) != null) {
                        jdcVar.O(true);
                        break;
                    }
                }
                break;
            case 12:
                otc otcVar = (otc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    otcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        n01.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    otcVar.a(str);
                    break;
                }
                break;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                ((syc) obj3).h = false;
                break;
            default:
                ((mm3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
