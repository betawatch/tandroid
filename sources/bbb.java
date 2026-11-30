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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements zec {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        ccc cccVar;
        String str;
        byte b = this.a;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                hbb hbbVar = (hbb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                if (hbbVar.c2 || hbbVar.b2 != null) {
                    TLRPC.WebPage webPage = hbbVar.b2;
                    cbb cbbVar = new cbb(hbbVar, (byte) 0);
                    int i = fbb.b;
                    tac K = tac.K(fbb.class);
                    K.H = webPage;
                    K.E = cbbVar;
                    arrayList.add(K);
                }
                arrayList.add(tac.k(hbbVar.T1));
                arrayList.add(tac.B(1, null));
                tac i2 = tac.i(2, sc6.M0(2131744283, null));
                i2.L(hbbVar.h2);
                arrayList.add(i2);
                if (hbbVar.h2) {
                    arrayList.add(tac.k(hbbVar.U1));
                }
                arrayList.add(tac.B(3, null));
                arrayList.add(tac.k(hbbVar.V1));
                break;
            case 1:
                jeb jebVar = (jeb) obj3;
                Float f = (Float) obj2;
                long duration = jebVar.Y0.getDuration() < 100 ? jebVar.L1.h0 : jebVar.Y0.getDuration();
                float floatValue = ((f.floatValue() / 0.96f) * 0.04f) + f.floatValue();
                rab rabVar = jebVar.L1;
                float f2 = rabVar.a0;
                float f3 = rabVar.Z;
                float f4 = (f2 - f3) * floatValue;
                float f5 = duration;
                long j = (long) (f4 * f5);
                ydb ydbVar = jebVar.Y0;
                long j2 = (long) ((f3 * f5) + j);
                jebVar.N1 = j2;
                ydbVar.m(j2);
                ndb ndbVar = jebVar.w1;
                if (ndbVar != null) {
                    ndbVar.setCoverTime(jebVar.N1);
                }
                rab rabVar2 = jebVar.L1;
                if (rabVar2 != null && rabVar2.g) {
                    rabVar2.j = true;
                    break;
                }
                break;
            case 2:
                ((rhb) obj3).X((ArrayList) obj, (ccc) obj2);
                break;
            case 3:
                ((ikb) obj3).C0((ArrayList) obj, (ccc) obj2);
                break;
            case 4:
                hkb hkbVar = (hkb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                arrayList2.add(tac.k(hkbVar.T1));
                arrayList2.add(tac.k(hkbVar.U1));
                break;
            case 5:
                ((tub) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 6:
                ((mvb) obj3).X((ArrayList) obj, (ccc) obj2);
                break;
            case 7:
                bwb bwbVar = (bwb) obj3;
                k05 k05Var = bwbVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                bwbVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                bwbVar.w = paint;
                Bitmap bitmap2 = bwbVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                bwbVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                gl.i(colorMatrix, pqb.I.o() ? 0.05f : 0.25f);
                gl.h(colorMatrix, pqb.I.o() ? -0.02f : -0.04f);
                bwbVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                bwbVar.x = new Matrix();
                k05Var.a(bitmap);
                uk0.c(k05Var, bwbVar.b);
                bwbVar.G.d();
                break;
            case 8:
                i6c i6cVar = (i6c) obj3;
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                s5c s5cVar = i6cVar.y1;
                h6c h6cVar = i6cVar.H1;
                if (str2 == null) {
                    if (!i6cVar.J) {
                        if (!i6cVar.O1) {
                            mqb.x(null, bool.booleanValue() ? 2131743594 : 2131743593, new e31((FrameLayout) i6cVar.b, i6cVar.J0), null);
                            d6c d6cVar = i6cVar.w1.e;
                            String str3 = i6cVar.v1;
                            i6cVar.u1 = str3;
                            d6cVar.setText(i6c.K0(str3, null, null));
                            h6cVar.D(s5cVar);
                            break;
                        } else {
                            i6cVar.dismiss();
                            ep7.e().k(ep7.S4, 1, sc6.M0(bool.booleanValue() ? 2131743594 : 2131743593, null));
                            break;
                        }
                    }
                } else {
                    i6cVar.O1 = false;
                    i6cVar.z1.setText(i6cVar.N0(str2));
                    h6cVar.D(s5cVar);
                    break;
                }
                break;
            case 9:
                ((ecc) obj3).X((ArrayList) obj, (ccc) obj2);
                break;
            case 10:
                otc otcVar = (otc) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    otcVar.V0 = true;
                    otcVar.W0 = password.has_password;
                    va vaVar = otcVar.a;
                    if (vaVar != null && (cccVar = vaVar.g3) != null) {
                        cccVar.O(true);
                        break;
                    }
                }
                break;
            case 11:
                asc ascVar = (asc) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    ascVar.a(null);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        n01.u(S.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    ascVar.a(str);
                    break;
                }
                break;
            case 12:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            case 13:
                ((hxc) obj3).h = false;
                break;
            default:
                ((km3) obj3).a((TLRPC.TL_messages_botWidgetQueryAnswer) obj, (TLRPC.TL_error) obj2);
                break;
        }
    }
}
