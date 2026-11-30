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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p8c implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ p8c(PhotoViewer photoViewer, String str, uq6 uq6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = uq6Var;
        this.b = j;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                y8c y8cVar = (y8c) obj4;
                a77 a77Var = (a77) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = a77Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                y8cVar.getMessagesStorage().Z1(j, a77Var.k);
                lq7.f(y8cVar.currentAccount).k(lq7.M1, a77Var, Boolean.TRUE);
                break;
            case 1:
                ((n92) obj4).f0((id) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (yg1) obj);
                break;
            case 2:
                bh3 bh3Var = (bh3) obj4;
                ah3 ah3Var = (ah3) obj2;
                ((id) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    qfb D = qfb.D(bh3Var.f0.getParentActivity(), bh3Var.f);
                    D.O = j;
                    gfb gfbVar = D.d1;
                    if (gfbVar != null) {
                        gfbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(lfb.c(ah3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((id) obj3).dismiss();
                gk3 gk3Var = ((cj3) obj4).b;
                gk3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                ak3 ak3Var = gk3Var.E2;
                gk3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (ak3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(th7.a(-j, 0L));
                    ak3Var.q(gk3Var, arrayList, null, false, gk3Var.L2, gk3Var.M2, gk3Var.N2, null);
                    break;
                }
                break;
            case 4:
                b94 b94Var = (b94) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = b94Var.a;
                tL_getFactCheck.peer = ef7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    a94 a94Var = (a94) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(a94Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(a94Var.a));
                    } else {
                        b94Var.d.remove(a94Var);
                        ngc ngcVar = (ngc) hashMap.get(a94Var);
                        if (ngcVar != null) {
                            ngcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    lq7.f(i).k(lq7.C3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new au0((Object) b94Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                ez4 ez4Var = (ez4) obj3;
                m01 m01Var = (m01) obj;
                m01Var.d();
                ez4Var.l1(j, new ku0(obj4, (Object) m01Var, obj2, (Object) ez4Var, (byte) 11));
                break;
            case 6:
                ef7 ef7Var = (ef7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                my myVar = (my) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    ef7Var.L4.add(Long.valueOf(j));
                    ef7Var.S4(true);
                    if (S != null) {
                        e31.b0(S).P(R.raw.chats_infotip, hl.E2(hl.O2(xd6.M0(2131745294, null), -1, 2, new bw1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    myVar.run();
                    break;
                } else if (S != null) {
                    e31.b0(S).I(R.raw.error, xd6.M0(2131754296, null), xd6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                uq6 uq6Var = (uq6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (bitmap == null) {
                    hl.d3(new fd8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(hl.M(26.0f), hl.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        hl.d3(new nc7((Object) photoViewer, (Object) uq6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        ed4.g(e, true);
                        hl.d3(new fd8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                sya syaVar = (sya) obj4;
                syaVar.f2.setLoading(false);
                s66 s66Var = new s66(26, syaVar.a, syaVar.J0, syaVar.getContext(), new qu0(syaVar, (byte) 13));
                s66Var.s1((yg1) obj);
                s66Var.r1((TL_stories.TL_premium_boostsStatus) obj3, true);
                s66Var.t1(j);
                TLRPC.Chat M0 = ((ef7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    s66Var.L2 = new sm0(syaVar, M0);
                }
                s66Var.show();
                break;
            case 9:
                z9b z9bVar = (z9b) obj4;
                ngc ngcVar2 = (ngc) obj3;
                ef7 ef7Var2 = (ef7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    ngcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    zg1 G0 = ef7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new p8c((Object) z9bVar, (Object) ngcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    ngcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                z9b z9bVar2 = (z9b) obj4;
                ngc ngcVar3 = (ngc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                yg1 yg1Var = (yg1) obj;
                if (yg1Var == null) {
                    ngcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    jua juaVar = z9bVar2.i(j) ? new jua(z9bVar2, j, (byte) 3) : null;
                    int i4 = s66.R2;
                    if (Q != null && Q.getContext() != null) {
                        s66 s66Var2 = new s66(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        s66Var2.s1(yg1Var);
                        s66Var2.r1(tL_premium_boostsStatus2, true);
                        s66Var2.t1(j);
                        s66Var2.L2 = juaVar;
                        s66Var2.show();
                    }
                    ngcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ p8c(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ p8c(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ p8c(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
