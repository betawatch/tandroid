// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qac implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qac(PhotoViewer photoViewer, String str, ms6 ms6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = ms6Var;
        this.b = j;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                zac zacVar = (zac) obj4;
                u87 u87Var = (u87) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = u87Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                zacVar.getMessagesStorage().a2(j, u87Var.k);
                es7.f(zacVar.currentAccount).k(es7.M1, u87Var, Boolean.TRUE);
                break;
            case 1:
                ((va2) obj4).g0((qd) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (yh1) obj);
                break;
            case 2:
                oi3 oi3Var = (oi3) obj4;
                ni3 ni3Var = (ni3) obj2;
                ((qd) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    ohb D = ohb.D(oi3Var.f0.getParentActivity(), oi3Var.f);
                    D.O = j;
                    ehb ehbVar = D.d1;
                    if (ehbVar != null) {
                        ehbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(jhb.c(ni3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((qd) obj3).dismiss();
                sl3 sl3Var = ((pk3) obj4).b;
                sl3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                ml3 ml3Var = sl3Var.E2;
                sl3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (ml3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(oj7.a(-j, 0L));
                    ml3Var.r(sl3Var, arrayList, null, false, sl3Var.L2, sl3Var.M2, sl3Var.N2, null);
                    break;
                }
                break;
            case 4:
                ra4 ra4Var = (ra4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ra4Var.a;
                tL_getFactCheck.peer = ah7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    qa4 qa4Var = (qa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(qa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(qa4Var.a));
                    } else {
                        ra4Var.d.remove(qa4Var);
                        qic qicVar = (qic) hashMap.get(qa4Var);
                        if (qicVar != null) {
                            qicVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    es7.f(i).k(es7.C3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new zu0((Object) ra4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                w05 w05Var = (w05) obj3;
                k11 k11Var = (k11) obj;
                k11Var.d();
                w05Var.f1(j, new jv0(obj4, (Object) k11Var, obj2, (Object) w05Var, (byte) 11));
                break;
            case 6:
                ah7 ah7Var = (ah7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                mz mzVar = (mz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ah7Var.N4.add(Long.valueOf(j));
                    ah7Var.T4(true);
                    if (S != null) {
                        c41.b0(S).P(R.raw.chats_infotip, pl.F2(pl.P2(qf6.M0(2131745287, null), -1, 2, new bx1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    mzVar.run();
                    break;
                } else if (S != null) {
                    c41.b0(S).I(R.raw.error, qf6.M0(2131754296, null), qf6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                ms6 ms6Var = (ms6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    pl.e3(new ze8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(pl.M(26.0f), pl.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        pl.e3(new ce7((Object) photoViewer, (Object) ms6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        ve4.g(e, true);
                        pl.e3(new ze8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                q0b q0bVar = (q0b) obj4;
                q0bVar.b2.setLoading(false);
                k86 k86Var = new k86(26, q0bVar.a, q0bVar.H0, q0bVar.getContext(), new pv0(q0bVar, (byte) 13));
                k86Var.m1((yh1) obj);
                k86Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                k86Var.n1(j);
                TLRPC.Chat M0 = ((ah7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    k86Var.H2 = new qn0(q0bVar, M0);
                }
                k86Var.show();
                break;
            case 9:
                xbb xbbVar = (xbb) obj4;
                qic qicVar2 = (qic) obj3;
                ah7 ah7Var2 = (ah7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    qicVar2.a(Boolean.FALSE);
                    break;
                } else {
                    zh1 G0 = ah7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qac((Object) xbbVar, (Object) qicVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    qicVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                xbb xbbVar2 = (xbb) obj4;
                qic qicVar3 = (qic) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                yh1 yh1Var = (yh1) obj;
                if (yh1Var == null) {
                    qicVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    hwa hwaVar = xbbVar2.i(j) ? new hwa(xbbVar2, j, (byte) 3) : null;
                    int i4 = k86.N2;
                    if (Q != null && Q.getContext() != null) {
                        k86 k86Var2 = new k86(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        k86Var2.m1(yh1Var);
                        k86Var2.l1(tL_premium_boostsStatus2, true);
                        k86Var2.n1(j);
                        k86Var2.H2 = hwaVar;
                        k86Var2.show();
                    }
                    qicVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ qac(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ qac(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ qac(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
