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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9b implements lhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        oec oecVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                t9b t9bVar = (t9b) obj3;
                CharSequence charSequence = (CharSequence) obj;
                t9bVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = ov6.b0(t9bVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(bgc.t0).sendRequest(tL_stickers_renameStickerSet, new ih1((shc) obj2, b2));
                break;
            case 1:
                rdb rdbVar = (rdb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (rdbVar.Y1 || rdbVar.X1 != null) {
                    TLRPC.WebPage webPage = rdbVar.X1;
                    mdb mdbVar = new mdb(rdbVar, (byte) 0);
                    int i = pdb.b;
                    fdc L = fdc.L(pdb.class);
                    L.H = webPage;
                    L.E = mdbVar;
                    arrayList.add(L);
                }
                arrayList.add(fdc.k(rdbVar.P1));
                arrayList.add(fdc.C(1, null));
                fdc i2 = fdc.i(2, ve6.M0(2131744283, null));
                i2.M(rdbVar.d2);
                arrayList.add(i2);
                if (rdbVar.d2) {
                    arrayList.add(fdc.k(rdbVar.Q1));
                }
                arrayList.add(fdc.C(3, null));
                arrayList.add(fdc.k(rdbVar.R1));
                break;
            case 2:
                ugb ugbVar = (ugb) obj3;
                Float f = (Float) obj2;
                long duration = ugbVar.Y0.getDuration() < 100 ? ugbVar.L1.h0 : ugbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                cdb cdbVar = ugbVar.L1;
                float f2 = cdbVar.a0;
                float f3 = cdbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                jgb jgbVar = ugbVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                ugbVar.N1 = j2;
                jgbVar.m(j2);
                yfb yfbVar = ugbVar.w1;
                if (yfbVar != null) {
                    yfbVar.setCoverTime(ugbVar.N1);
                }
                cdb cdbVar2 = ugbVar.L1;
                if (cdbVar2 != null && cdbVar2.g) {
                    cdbVar2.j = true;
                    break;
                }
                break;
            case 3:
                ((dkb) obj3).Y((ArrayList) obj, (oec) obj2);
                break;
            case 4:
                ((vmb) obj3).C0((ArrayList) obj, (oec) obj2);
                break;
            case 5:
                umb umbVar = (umb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(fdc.k(umbVar.P1));
                arrayList2.add(fdc.k(umbVar.Q1));
                break;
            case 6:
                ((fxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 7:
                ((zxb) obj3).Y((ArrayList) obj, (oec) obj2);
                break;
            case 8:
                oyb oybVar = (oyb) obj3;
                d25 d25Var = oybVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                oybVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                oybVar.w = paint;
                Bitmap bitmap2 = oybVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                oybVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, ctb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, ctb.I.o() ? -0.02f : -0.04f);
                oybVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                oybVar.x = new Matrix();
                d25Var.a(bitmap);
                fl0.d(d25Var, oybVar.b);
                oybVar.G.d();
                break;
            case 9:
                u8c u8cVar = (u8c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                e8c e8cVar = u8cVar.u1;
                t8c t8cVar = u8cVar.D1;
                if (str2 == null) {
                    if (!u8cVar.I) {
                        if (!u8cVar.K1) {
                            nsb.y(null, bool.booleanValue() ? 2131743594 : 2131743593, new p31((FrameLayout) u8cVar.b, u8cVar.H0), null);
                            p8c p8cVar = u8cVar.s1.e;
                            String str3 = u8cVar.r1;
                            u8cVar.q1 = str3;
                            p8cVar.setText(u8c.E0(str3, null, null));
                            t8cVar.D(e8cVar);
                            break;
                        } else {
                            u8cVar.dismiss();
                            nr7.e().k(nr7.S4, 1, ve6.M0(bool.booleanValue() ? 2131743594 : 2131743593, null));
                            break;
                        }
                    }
                } else {
                    u8cVar.K1 = false;
                    u8cVar.v1.setText(u8cVar.H0(str2));
                    t8cVar.D(e8cVar);
                    break;
                }
                break;
            case 10:
                ((qec) obj3).Y((ArrayList) obj, (oec) obj2);
                break;
            case 11:
                cwc cwcVar = (cwc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    cwcVar.a1 = true;
                    cwcVar.b1 = password.has_password;
                    va vaVar = cwcVar.a;
                    if (vaVar != null && (oecVar = vaVar.g3) != null) {
                        oecVar.O(true);
                        break;
                    }
                }
                break;
            case 12:
                ruc rucVar = (ruc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    rucVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        y01.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    rucVar.a(str);
                    break;
                }
                break;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                ((vzc) obj3).h = false;
                break;
            default:
                ((fn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
