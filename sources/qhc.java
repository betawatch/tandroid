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
import org.telegram.tlgen.TLMethod_messages_getFactCheck;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qhc implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qhc(PhotoViewer photoViewer, String str, xv6 xv6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = xv6Var;
        this.b = j;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        byte b2 = 5;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                bic bicVar = (bic) obj4;
                fc7 fc7Var = (fc7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = fc7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                bicVar.getMessagesStorage().c2(j, fc7Var.k);
                xw7.f(bicVar.currentAccount).k(xw7.O1, fc7Var, Boolean.TRUE);
                break;
            case 1:
                ((eb2) obj4).g0((de) obj3, (TL_stories.TL_premium_boostsStatus) obj2, this.b, (fi1) obj);
                break;
            case 2:
                kj3 kj3Var = (kj3) obj4;
                jj3 jj3Var = (jj3) obj2;
                ((de) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    xnb D = xnb.D(kj3Var.f0.getParentActivity(), kj3Var.f);
                    D.O = j;
                    onb onbVar = D.d1;
                    if (onbVar != null) {
                        onbVar.setDialogId(j);
                    }
                    D.N = false;
                    D.R(tnb.c(jj3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((de) obj3).dismiss();
                om3 om3Var = ((kl3) obj4).b;
                om3Var.getMessagesController().d3(Long.valueOf(j), null, 32);
                im3 im3Var = om3Var.E2;
                om3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (im3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dn7.a(-j, 0L));
                    im3Var.r(om3Var, arrayList, null, false, om3Var.L2, om3Var.M2, om3Var.N2, null);
                    break;
                }
                break;
            case 4:
                lb4 lb4Var = (lb4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                TLMethod_messages_getFactCheck tLMethod_messages_getFactCheck = new TLMethod_messages_getFactCheck();
                int i = lb4Var.a;
                tLMethod_messages_getFactCheck.peer = pk7.u1(i).l1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    kb4 kb4Var = (kb4) arrayList2.get(i3);
                    TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) arrayList3.get(i3);
                    if (tL_factCheck == null) {
                        arrayList4.add(kb4Var);
                        tLMethod_messages_getFactCheck.msg_id.add(Integer.valueOf(kb4Var.a));
                    } else {
                        lb4Var.d.remove(kb4Var);
                        cqc cqcVar = (cqc) hashMap.get(kb4Var);
                        if (cqcVar != null) {
                            cqcVar.a(tL_factCheck);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    xw7.f(i).k(xw7.H3, new Object[0]);
                }
                if (!tLMethod_messages_getFactCheck.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getFactCheck, new fv0((Object) lb4Var, (Object) tLMethod_messages_getFactCheck, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                o35 o35Var = (o35) obj3;
                r11 r11Var = (r11) obj;
                r11Var.d();
                o35Var.j1(j, new pv0(obj4, (Object) r11Var, obj2, (Object) o35Var, (byte) 11));
                break;
            case 6:
                pk7 pk7Var = (pk7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                yz yzVar = (yz) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    pk7Var.P4.add(Long.valueOf(j));
                    pk7Var.V4(true);
                    if (T != null) {
                        j41.b0(T).P(R.raw.chats_infotip, bm.H2(bm.R2(wi6.M0(2131745158, null), -1, 2, new hh0(T, b2), null), true)).k(true);
                    }
                    zArr[0] = true;
                    yzVar.run();
                    break;
                } else if (T != null) {
                    j41.b0(T).I(R.raw.error, wi6.M0(2131754296, null), wi6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                xv6 xv6Var = (xv6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (bitmap == null) {
                    bm.g3(new gk8(photoViewer, (byte) 15));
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
                        bm.g3(new rh7((Object) photoViewer, (Object) xv6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        zf4.g(e, true);
                        bm.g3(new gk8(photoViewer, (byte) 16));
                        return;
                    }
                }
            case 8:
                o6b o6bVar = (o6b) obj4;
                o6bVar.b2.setLoading(false);
                qb6 qb6Var = new qb6(26, o6bVar.a, o6bVar.H0, o6bVar.getContext(), new vv0(o6bVar, (byte) 14));
                qb6Var.n1((fi1) obj);
                qb6Var.m1((TL_stories.TL_premium_boostsStatus) obj3, true);
                qb6Var.o1(j);
                TLRPC.Chat M0 = ((pk7) obj2).M0(Long.valueOf(-j));
                if (M0 != null) {
                    qb6Var.H2 = new zn0(o6bVar, M0);
                }
                qb6Var.show();
                break;
            case 9:
                yhb yhbVar = (yhb) obj4;
                cqc cqcVar2 = (cqc) obj3;
                pk7 pk7Var2 = (pk7) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                if (tL_premium_boostsStatus == null) {
                    cqcVar2.a(Boolean.FALSE);
                    break;
                } else {
                    gi1 G0 = pk7Var2.G0();
                    long j2 = this.b;
                    G0.b(j2, tL_premium_boostsStatus, new qhc((Object) yhbVar, (Object) cqcVar2, j2, (Object) tL_premium_boostsStatus, (byte) 10));
                    cqcVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                yhb yhbVar2 = (yhb) obj4;
                cqc cqcVar3 = (cqc) obj3;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj2;
                fi1 fi1Var = (fi1) obj;
                if (fi1Var == null) {
                    cqcVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    fr9 fr9Var = yhbVar2.i(j) ? new fr9(yhbVar2, j, (byte) 5) : null;
                    int i4 = qb6.N2;
                    if (R != null && R.getContext() != null) {
                        qb6 qb6Var2 = new qb6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        qb6Var2.n1(fi1Var);
                        qb6Var2.m1(tL_premium_boostsStatus2, true);
                        qb6Var2.o1(j);
                        qb6Var2.H2 = fr9Var;
                        qb6Var2.show();
                    }
                    cqcVar3.a(Boolean.FALSE);
                    break;
                }
        }
    }

    public /* synthetic */ qhc(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ qhc(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ qhc(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
