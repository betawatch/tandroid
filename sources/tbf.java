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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class tbf implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ tbf(PhotoViewer photoViewer, String str, vp6 vp6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = vp6Var;
        this.b = j;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                fcf fcfVar = (fcf) obj4;
                n57 n57Var = (n57) obj3;
                String str = (String) obj2;
                h1d h1dVar = (h1d) obj;
                a9c a9cVar = n57Var.k;
                a9cVar.translatedSummaryLanguage = h1dVar != null ? str : null;
                a9cVar.translatedSummaryText = h1dVar;
                if (h1dVar == null) {
                    a9cVar.summarizedOpen = false;
                }
                fcfVar.getMessagesStorage().e2(j, n57Var.k);
                jq7.f(fcfVar.currentAccount).k(jq7.O1, n57Var, Boolean.TRUE);
                break;
            case 1:
                ((b92) obj4).m0((bf) obj3, (usd) obj2, this.b, (ph1) obj);
                break;
            case 2:
                gh3 gh3Var = (gh3) obj4;
                fh3 fh3Var = (fh3) obj2;
                ((bf) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    e9b D = e9b.D(gh3Var.i0.getParentActivity(), gh3Var.f);
                    D.R = j;
                    v8b v8bVar = D.g1;
                    if (v8bVar != null) {
                        v8bVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(a9b.c(fh3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((bf) obj3).dismiss();
                dk3 dk3Var = (dk3) ((xy6) obj4).c;
                dk3Var.getMessagesController().e3(Long.valueOf(j), null, 32);
                xj3 xj3Var = dk3Var.H2;
                dk3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (xj3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(gg7.a(-j, 0L));
                    xj3Var.s(dk3Var, arrayList, null, false, dk3Var.O2, dk3Var.P2, dk3Var.Q2, null);
                    break;
                }
                break;
            case 4:
                q84 q84Var = (q84) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                oae oaeVar = new oae();
                oaeVar.msg_id = new ArrayList<>();
                int i = q84Var.a;
                oaeVar.peer = rd7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    p84 p84Var = (p84) arrayList2.get(i3);
                    mvb mvbVar = (mvb) arrayList3.get(i3);
                    if (mvbVar == null) {
                        arrayList4.add(p84Var);
                        oaeVar.msg_id.add(Integer.valueOf(p84Var.a));
                    } else {
                        q84Var.d.remove(p84Var);
                        xjf xjfVar = (xjf) hashMap.get(p84Var);
                        if (xjfVar != null) {
                            xjfVar.a(mvbVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    jq7.f(i).k(jq7.H3, new Object[0]);
                }
                if (!oaeVar.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(oaeVar, new cv0((Object) q84Var, (Object) oaeVar, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                vz4 vz4Var = (vz4) obj3;
                o11 o11Var = (o11) obj;
                o11Var.d();
                vz4Var.j1(j, new mv0(obj4, (Object) o11Var, obj2, (Object) vz4Var, (byte) 11));
                break;
            case 6:
                rd7 rd7Var = (rd7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                h00 h00Var = (h00) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    rd7Var.T4.add(Long.valueOf(j));
                    rd7Var.X4(true);
                    if (T != null) {
                        d41.b0(T).P(R.raw.chats_infotip, pm.I2(pm.S2(md6.M0(2131745097, null), -1, 2, new qh0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    h00Var.run();
                    break;
                } else if (T != null) {
                    d41.b0(T).I(R.raw.error, md6.M0(2131754296, null), md6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                vp6 vp6Var = (vp6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (bitmap == null) {
                    pm.h3(new lc8(photoViewer, (byte) 18));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(pm.M(26.0f), pm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        pm.h3(new sa7((Object) photoViewer, (Object) vp6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        pm.h3(new lc8(photoViewer, (byte) 19));
                        return;
                    }
                }
            case 8:
                bta btaVar = (bta) obj4;
                btaVar.e2.setLoading(false);
                u56 u56Var = new u56(26, btaVar.a, btaVar.K0, btaVar.getContext(), new sv0(btaVar, (byte) 14));
                u56Var.n1((ph1) obj);
                u56Var.m1((usd) obj3, true);
                u56Var.o1(j);
                jlb O0 = ((rd7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    u56Var.K2 = new io0(btaVar, O0);
                }
                u56Var.show();
                break;
            case 9:
                o3b o3bVar = (o3b) obj4;
                xjf xjfVar2 = (xjf) obj3;
                rd7 rd7Var2 = (rd7) obj2;
                usd usdVar = (usd) obj;
                if (usdVar == null) {
                    xjfVar2.a(Boolean.FALSE);
                    break;
                } else {
                    xy6 I0 = rd7Var2.I0();
                    long j2 = this.b;
                    I0.W(j2, usdVar, new tbf((Object) o3bVar, (Object) xjfVar2, j2, (Object) usdVar, (byte) 10));
                    xjfVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                o3b o3bVar2 = (o3b) obj4;
                xjf xjfVar3 = (xjf) obj3;
                usd usdVar2 = (usd) obj2;
                ph1 ph1Var = (ph1) obj;
                if (ph1Var == null) {
                    xjfVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    po9 po9Var = o3bVar2.i(j) ? new po9(o3bVar2, j, (byte) 7) : null;
                    int i4 = u56.Q2;
                    if (R != null && R.getContext() != null) {
                        u56 u56Var2 = new u56(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        u56Var2.n1(ph1Var);
                        u56Var2.m1(usdVar2, true);
                        u56Var2.o1(j);
                        u56Var2.K2 = po9Var;
                        u56Var2.show();
                    }
                    xjfVar3.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tbf(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ tbf(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ tbf(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
