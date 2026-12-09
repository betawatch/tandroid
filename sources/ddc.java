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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ddc implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ddc(PhotoViewer photoViewer, String str, hu6 hu6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = hu6Var;
        this.b = j;
    }

    @Override // glc
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ndc ndcVar = (ndc) obj4;
                pa7 pa7Var = (pa7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = pa7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                ndcVar.getMessagesStorage().a2(j, pa7Var.k);
                dv7.f(ndcVar.currentAccount).k(dv7.O1, pa7Var, Boolean.TRUE);
                break;
            case 1:
                ((eb2) obj4).g0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (hi1) obj);
                break;
            case 2:
                zi3 zi3Var = (zi3) obj4;
                yi3 yi3Var = (yi3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    gkb D = gkb.D(zi3Var.f0.getParentActivity(), zi3Var.f);
                    D.O = j;
                    wjb wjbVar = D.d1;
                    if (wjbVar != null) {
                        wjbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(bkb.c(yi3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((de) obj3).dismiss();
                bm3 bm3Var = ((yk3) obj4).b;
                bm3Var.getMessagesController().c3(Long.valueOf(j), null, 32);
                vl3 vl3Var = bm3Var.E2;
                bm3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (vl3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(ll7.a(-j, 0L));
                    vl3Var.r(bm3Var, arrayList, null, false, bm3Var.L2, bm3Var.M2, bm3Var.N2, null);
                    break;
                }
                break;
            case 4:
                ya4 ya4Var = (ya4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLRPC.TL_getFactCheck tL_getFactCheck = new TLRPC.TL_getFactCheck();
                int i = ya4Var.a;
                tL_getFactCheck.peer = xi7.s1(i).j1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    xa4 xa4Var = (xa4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(xa4Var);
                        tL_getFactCheck.msg_id.add(Integer.valueOf(xa4Var.a));
                    } else {
                        ya4Var.d.remove(xa4Var);
                        glc glcVar = (glc) hashMap.get(xa4Var);
                        if (glcVar != null) {
                            glcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    dv7.f(i).k(dv7.E3, new Object[0]);
                }
                if (!tL_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tL_getFactCheck, new jv0((Object) ya4Var, (Object) tL_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                o25 o25Var = (o25) obj3;
                u11 u11Var = (u11) obj;
                u11Var.d();
                o25Var.f1(j, new tv0(obj4, (Object) u11Var, obj2, (Object) o25Var, (byte) 11));
                break;
            case 6:
                xi7 xi7Var = (xi7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                xz xzVar = (xz) obj2;
                e S = LaunchActivity.S();
                if (((Boolean) obj).booleanValue()) {
                    xi7Var.P4.add(Long.valueOf(j));
                    xi7Var.T4(true);
                    if (S != null) {
                        m41.b0(S).P(R.raw.chats_infotip, bm.G2(bm.Q2(kh6.M0(2131745238, null), -1, 2, new jx1(S, (byte) 4), null), true)).k(true);
                    }
                    zArr[0] = true;
                    xzVar.run();
                    break;
                } else if (S != null) {
                    m41.b0(S).I(R.raw.error, kh6.M0(2131754296, null), kh6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                hu6 hu6Var = (hu6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.f3(new th8(photoViewer, (byte) 15));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(bm.M(26.0f), bm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        bm.f3(new gg7((Object) photoViewer, (Object) hu6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        mf4.g(e, true);
                        bm.f3(new th8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                h3b h3bVar = (h3b) obj4;
                h3bVar.b2.setLoading(false);
                fa6 fa6Var = new fa6(26, h3bVar.a, h3bVar.H0, h3bVar.getContext(), new zv0(h3bVar, (byte) 13));
                fa6Var.m1((hi1) obj);
                fa6Var.l1((TL_stories.TL_premium_boostsStatus) obj3, true);
                fa6Var.n1(j);
                TLRPC.Chat M0 = ((xi7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    fa6Var.H2 = new ao0(h3bVar, M0);
                }
                fa6Var.show();
                break;
            case 9:
                reb rebVar = (reb) obj4;
                glc glcVar2 = (glc) obj3;
                xi7 xi7Var2 = (xi7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    glcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    ii1 G0 = xi7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new ddc((Object) rebVar, (Object) glcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    glcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                reb rebVar2 = (reb) obj4;
                glc glcVar3 = (glc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                hi1 hi1Var = (hi1) obj;
                if (hi1Var == null) {
                    glcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e Q = LaunchActivity.Q();
                    zya zyaVar = rebVar2.i(j) ? new zya(rebVar2, j, (byte) 3) : null;
                    int i4 = fa6.N2;
                    if (Q != null && Q.getContext() != null) {
                        fa6 fa6Var2 = new fa6(18, Q.getCurrentAccount(), Q.getResourceProvider(), Q.getContext(), Q);
                        fa6Var2.m1(hi1Var);
                        fa6Var2.l1(tL_premium_boostsStatus2, true);
                        fa6Var2.n1(j);
                        fa6Var2.H2 = zyaVar;
                        fa6Var2.show();
                    }
                    glcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ ddc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ ddc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ ddc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
