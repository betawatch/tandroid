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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class k3f implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ k3f(PhotoViewer photoViewer, String str, bw6 bw6Var, long j) {
        this.a = (byte) 7;
        this.c = photoViewer;
        this.e = str;
        this.d = bw6Var;
        this.b = j;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        long j = this.b;
        Object obj2 = this.e;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = (x3f) obj4;
                dc7 dc7Var = (dc7) obj3;
                String str = (String) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.Message message = dc7Var.k;
                message.translatedSummaryLanguage = tL_textWithEntities != null ? str : null;
                message.translatedSummaryText = tL_textWithEntities;
                if (tL_textWithEntities == null) {
                    message.summarizedOpen = false;
                }
                x3fVar.getMessagesStorage().e2(j, dc7Var.k);
                ex7.f(x3fVar.currentAccount).k(ex7.O1, dc7Var, Boolean.TRUE);
                break;
            case 1:
                ((bb2) obj4).o0((ze) obj3, (ujd) obj2, this.b, (ki1) obj);
                break;
            case 2:
                ak3 ak3Var = (ak3) obj4;
                zj3 zj3Var = (zj3) obj2;
                ((ze) obj3).dismiss();
                if (((Boolean) obj).booleanValue()) {
                    rlb D = rlb.D(ak3Var.i0.getParentActivity(), ak3Var.f);
                    D.R = j;
                    ilb ilbVar = D.g1;
                    if (ilbVar != null) {
                        ilbVar.setDialogId(j);
                    }
                    D.Q = false;
                    D.R(nlb.c(zj3Var));
                    break;
                }
                break;
            case 3:
                e[] eVarArr = (e[]) obj2;
                ((ze) obj3).dismiss();
                an3 an3Var = ((zl3) obj4).b;
                an3Var.getMessagesController().e3(Long.valueOf(j), null, 32);
                um3 um3Var = an3Var.H2;
                an3Var.removeSelfFromStack();
                if (eVarArr[1] != null) {
                    eVarArr[0].removeSelfFromStack();
                    eVarArr[1].finishFragment();
                } else {
                    eVarArr[0].finishFragment();
                }
                if (um3Var != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(bn7.a(-j, 0L));
                    um3Var.t(an3Var, arrayList, null, false, an3Var.O2, an3Var.P2, an3Var.Q2, null);
                    break;
                }
                break;
            case 4:
                jc4 jc4Var = (jc4) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                HashMap hashMap = (HashMap) obj2;
                ArrayList arrayList3 = (ArrayList) obj;
                i1e i1eVar = new i1e();
                i1eVar.msg_id = new ArrayList<>();
                int i = jc4Var.a;
                i1eVar.peer = mk7.w1(i).n1(j);
                ArrayList arrayList4 = new ArrayList();
                int i2 = 0;
                for (int i3 = 0; i3 < arrayList3.size(); i3++) {
                    ic4 ic4Var = (ic4) arrayList2.get(i3);
                    x2c x2cVar = (x2c) arrayList3.get(i3);
                    if (x2cVar == null) {
                        arrayList4.add(ic4Var);
                        i1eVar.msg_id.add(Integer.valueOf(ic4Var.a));
                    } else {
                        jc4Var.d.remove(ic4Var);
                        ubf ubfVar = (ubf) hashMap.get(ic4Var);
                        if (ubfVar != null) {
                            ubfVar.a(x2cVar);
                            i2++;
                        }
                    }
                }
                if (i2 > 0) {
                    ex7.f(i).k(ex7.H3, new Object[0]);
                }
                if (!i1eVar.msg_id.isEmpty()) {
                    ConnectionsManager.getInstance(i).sendRequest(i1eVar, new rv0((Object) jc4Var, (Object) i1eVar, (Object) arrayList4, (Object) hashMap, (byte) 5));
                    break;
                }
                break;
            case 5:
                k45 k45Var = (k45) obj3;
                e21 e21Var = (e21) obj;
                e21Var.d();
                k45Var.j1(j, new bw0(obj4, (Object) e21Var, obj2, (Object) k45Var, (byte) 11));
                break;
            case 6:
                mk7 mk7Var = (mk7) obj4;
                boolean[] zArr = (boolean[]) obj3;
                m00 m00Var = (m00) obj2;
                e T = LaunchActivity.T();
                if (((Boolean) obj).booleanValue()) {
                    mk7Var.T4.add(Long.valueOf(j));
                    mk7Var.X4(true);
                    if (T != null) {
                        v41.b0(T).P(R.raw.chats_infotip, nm.I2(nm.S2(fj6.M0(2131745097, null), -1, 2, new xh0(T, (byte) 5), null), true)).k(true);
                    }
                    zArr[0] = true;
                    m00Var.run();
                    break;
                } else if (T != null) {
                    v41.b0(T).I(R.raw.error, fj6.M0(2131754296, null), fj6.M0(2131754297, null)).j();
                    break;
                }
                break;
            case 7:
                PhotoViewer photoViewer = (PhotoViewer) obj4;
                String str2 = (String) obj2;
                bw6 bw6Var = (bw6) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (bitmap == null) {
                    nm.h3(new zj8(photoViewer, (byte) 18));
                    break;
                } else {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(new File(str2));
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                        fileOutputStream.close();
                        Bitmap createBitmap = Bitmap.createBitmap(nm.M(26.0f), nm.M(26.0f), Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        canvas.translate(createBitmap.getWidth() / 2.0f, createBitmap.getHeight() / 2.0f);
                        float max = Math.max(createBitmap.getWidth() / bitmap.getWidth(), createBitmap.getHeight() / bitmap.getHeight());
                        canvas.scale(max, max);
                        canvas.drawBitmap(bitmap, (-bitmap.getWidth()) / 2.0f, (-bitmap.getHeight()) / 2.0f, paint);
                        nm.h3(new sh7((Object) photoViewer, (Object) bw6Var, this.b, (Object) str2, (Object) createBitmap, (byte) 12));
                        break;
                    } catch (Exception e) {
                        ug4.g(e, true);
                        nm.h3(new zj8(photoViewer, (byte) 19));
                        return;
                    }
                }
            case 8:
                v4b v4bVar = (v4b) obj4;
                v4bVar.e2.setLoading(false);
                kb6 kb6Var = new kb6(26, v4bVar.a, v4bVar.K0, v4bVar.getContext(), new hw0(v4bVar, (byte) 14));
                kb6Var.n1((ki1) obj);
                kb6Var.m1((ujd) obj3, true);
                kb6Var.o1(j);
                bxb O0 = ((mk7) obj2).O0(Long.valueOf(-j));
                if (O0 != null) {
                    kb6Var.K2 = new ro0(v4bVar, O0);
                }
                kb6Var.show();
                break;
            case 9:
                xfb xfbVar = (xfb) obj4;
                ubf ubfVar2 = (ubf) obj3;
                mk7 mk7Var2 = (mk7) obj2;
                ujd ujdVar = (ujd) obj;
                if (ujdVar == null) {
                    ubfVar2.a(Boolean.FALSE);
                    break;
                } else {
                    li1 I0 = mk7Var2.I0();
                    long j2 = this.b;
                    I0.b(j2, ujdVar, new k3f((Object) xfbVar, (Object) ubfVar2, j2, (Object) ujdVar, (byte) 10));
                    ubfVar2.a(Boolean.FALSE);
                    break;
                }
            default:
                xfb xfbVar2 = (xfb) obj4;
                ubf ubfVar3 = (ubf) obj3;
                ujd ujdVar2 = (ujd) obj2;
                ki1 ki1Var = (ki1) obj;
                if (ki1Var == null) {
                    ubfVar3.a(Boolean.FALSE);
                    break;
                } else {
                    e R = LaunchActivity.R();
                    xy9 xy9Var = xfbVar2.i(j) ? new xy9(xfbVar2, j, (byte) 7) : null;
                    int i4 = kb6.Q2;
                    if (R != null && R.getContext() != null) {
                        kb6 kb6Var2 = new kb6(18, R.getCurrentAccount(), R.getResourceProvider(), R.getContext(), R);
                        kb6Var2.n1(ki1Var);
                        kb6Var2.m1(ujdVar2, true);
                        kb6Var2.o1(j);
                        kb6Var2.K2 = xy9Var;
                        kb6Var2.show();
                    }
                    ubfVar3.a(Boolean.FALSE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k3f(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
        this.e = obj3;
    }

    public /* synthetic */ k3f(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = j;
    }

    public /* synthetic */ k3f(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
        this.e = obj3;
    }
}
