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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aab implements jic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aab(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        lfc lfcVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                nab nabVar = (nab) obj3;
                CharSequence charSequence = (CharSequence) obj;
                nabVar.m1.setText(charSequence);
                TLRPC.TL_stickers_renameStickerSet tL_stickers_renameStickerSet = new TLRPC.TL_stickers_renameStickerSet();
                tL_stickers_renameStickerSet.stickerset = iw6.b0(nabVar.I1.set);
                tL_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(ygc.t0).sendRequest(tL_stickers_renameStickerSet, new wh1((qic) obj2, b2));
                break;
            case 1:
                meb mebVar = (meb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (mebVar.Y1 || mebVar.X1 != null) {
                    TLRPC.WebPage webPage = mebVar.X1;
                    geb gebVar = new geb(mebVar, (byte) 0);
                    int i = keb.b;
                    cec L = cec.L(keb.class);
                    L.H = webPage;
                    L.E = gebVar;
                    arrayList.add(L);
                }
                arrayList.add(cec.k(mebVar.P1));
                arrayList.add(cec.C(1, null));
                cec i2 = cec.i(2, qf6.M0(2131744274, null));
                i2.M(mebVar.d2);
                arrayList.add(i2);
                if (mebVar.d2) {
                    arrayList.add(cec.k(mebVar.Q1));
                }
                arrayList.add(cec.C(3, null));
                arrayList.add(cec.k(mebVar.R1));
                break;
            case 2:
                ohb ohbVar = (ohb) obj3;
                Float f = (Float) obj2;
                long duration = ohbVar.Y0.getDuration() < 100 ? ohbVar.L1.h0 : ohbVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                wdb wdbVar = ohbVar.L1;
                float f2 = wdbVar.a0;
                float f3 = wdbVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                dhb dhbVar = ohbVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                ohbVar.N1 = j2;
                dhbVar.m(j2);
                sgb sgbVar = ohbVar.w1;
                if (sgbVar != null) {
                    sgbVar.setCoverTime(ohbVar.N1);
                }
                wdb wdbVar2 = ohbVar.L1;
                if (wdbVar2 != null && wdbVar2.g) {
                    wdbVar2.j = true;
                    break;
                }
                break;
            case 3:
                ((xkb) obj3).Z((ArrayList) obj, (lfc) obj2);
                break;
            case 4:
                ((pnb) obj3).D0((ArrayList) obj, (lfc) obj2);
                break;
            case 5:
                onb onbVar = (onb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(cec.k(onbVar.P1));
                arrayList2.add(cec.k(onbVar.Q1));
                break;
            case 6:
                ((zxb) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 7:
                ((syb) obj3).Z((ArrayList) obj, (lfc) obj2);
                break;
            case 8:
                izb izbVar = (izb) obj3;
                y25 y25Var = izbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                izbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                izbVar.w = paint;
                Bitmap bitmap2 = izbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                izbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                pl.i(colorMatrix, wtb.I.o() ? 0.05f : 0.25f);
                pl.h(colorMatrix, wtb.I.o() ? -0.02f : -0.04f);
                izbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                izbVar.x = new Matrix();
                y25Var.a(bitmap);
                sl0.d(y25Var, izbVar.b);
                izbVar.G.d();
                break;
            case 9:
                p9c p9cVar = (p9c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                z8c z8cVar = p9cVar.u1;
                o9c o9cVar = p9cVar.D1;
                if (str2 == null) {
                    if (!p9cVar.I) {
                        if (!p9cVar.K1) {
                            zzb.x(null, bool.booleanValue() ? 2131743585 : 2131743584, new c41((FrameLayout) p9cVar.b, p9cVar.H0), null);
                            k9c k9cVar = p9cVar.s1.e;
                            String str3 = p9cVar.r1;
                            p9cVar.q1 = str3;
                            k9cVar.setText(p9c.E0(str3, null, null));
                            o9cVar.D(z8cVar);
                            break;
                        } else {
                            p9cVar.dismiss();
                            es7.e().k(es7.S4, 1, qf6.M0(bool.booleanValue() ? 2131743585 : 2131743584, null));
                            break;
                        }
                    }
                } else {
                    p9cVar.K1 = false;
                    p9cVar.v1.setText(p9cVar.H0(str2));
                    o9cVar.D(z8cVar);
                    break;
                }
                break;
            case 10:
                ((nfc) obj3).Z((ArrayList) obj, (lfc) obj2);
                break;
            case 11:
                ywc ywcVar = (ywc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    ywcVar.a1 = true;
                    ywcVar.b1 = password.has_password;
                    wa waVar = ywcVar.a;
                    if (waVar != null && (lfcVar = waVar.g3) != null) {
                        lfcVar.O(true);
                        break;
                    }
                }
                break;
            case 12:
                ovc ovcVar = (ovc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ovcVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        l11.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    ovcVar.a(str);
                    break;
                }
                break;
            case 13:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 14:
                ((s0d) obj3).h = false;
                break;
            default:
                ((yn3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
