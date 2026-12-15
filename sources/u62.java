// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Choreographer;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u62 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ u62(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048f  */
    @Override // qmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        cdb[] cdbVarArr;
        float f;
        Bitmap bitmap;
        byte b;
        float f2;
        float f3;
        float f4;
        float f5;
        byte b2 = 0;
        switch (this.a) {
            case 0:
                w62 w62Var = (w62) this.c;
                File file = (File) this.d;
                boolean z = this.b;
                Integer num = (Integer) obj;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w62Var.e;
                chatAttachAlertPhotoLayout.E0 = false;
                if (file != null && !chatAttachAlertPhotoLayout.d.W0) {
                    ChatAttachAlertPhotoLayout.W1 = false;
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(new File(file.getAbsolutePath()).getAbsolutePath(), options);
                        i = options.outWidth;
                        try {
                            i2 = options.outHeight;
                        } catch (Exception unused) {
                            i2 = 0;
                            int i3 = i;
                            int i4 = ChatAttachAlertPhotoLayout.a2;
                            ChatAttachAlertPhotoLayout.a2 = i4 - 1;
                            qu6 qu6Var = new qu6(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            qu6Var.L = true;
                            chatAttachAlertPhotoLayout.J0(qu6Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.a2;
                    ChatAttachAlertPhotoLayout.a2 = i42 - 1;
                    qu6 qu6Var2 = new qu6(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    qu6Var2.L = true;
                    chatAttachAlertPhotoLayout.J0(qu6Var2, z, false);
                }
                break;
            case 1:
                g54 g54Var = (g54) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = g54Var.r;
                h54 h54Var = g54Var.x;
                if (h54Var.N == g54Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        h54Var.E = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        g54Var.w.put(document.id, document);
                    }
                    g54Var.f.put(arrayList2, h54Var.O);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                jmc jmcVar = (jmc) this.d;
                boolean z3 = this.b;
                w85 w85Var = (w85) obj;
                if (w85Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.m("getSecretPhrase: local phrase unavailable: " + message);
                        jmcVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.S("getSecretPhrase: unlock canceled");
                        if (z3) {
                            jmcVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    jmcVar.a(w85Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                ju6 ju6Var = (ju6) this.d;
                cdb cdbVar = (cdb) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                fdb fdbVar = photoViewer.o5;
                if (!fdbVar.E || (cdbVarArr = fdbVar.I) == null || cdbVarArr.length <= 0) {
                    photoViewer.s5.setCutOutState(true);
                    photoViewer.g2(false, true);
                } else {
                    exb thanosEffect = photoViewer.o5.getThanosEffect();
                    fdb fdbVar2 = photoViewer.o5;
                    fdbVar2.M = true;
                    fdbVar2.F = cdbVar;
                    Bitmap n = photoViewer.B4.n();
                    int i6 = photoViewer.B4.V;
                    cdb cdbVar2 = fdbVar2.F;
                    Bitmap e = cdbVar2 == null ? fdbVar2.J : (!z4 || n == null) ? cdbVar2.e() : fdbVar2.f(n);
                    qu6 qu6Var3 = (qu6) photoViewer.g7.get(photoViewer.O4);
                    if (thanosEffect == null) {
                        Utilities.i.b(new yi8(photoViewer, e, b2));
                        photoViewer.o5.g();
                        photoViewer.f0.invalidate();
                        break;
                    } else {
                        fdb fdbVar3 = photoViewer.o5;
                        int i7 = photoViewer.B4.V;
                        fdbVar3.getClass();
                        String str = qu6Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : fdbVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(qu6Var3.j);
                        int width = decodeFile.getWidth();
                        int height = decodeFile.getHeight();
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(width, height, config);
                        Canvas canvas = new Canvas(createBitmap);
                        Paint paint = new Paint(3);
                        Paint paint2 = new Paint(3);
                        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
                        canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint2);
                        Rect rect = new Rect();
                        rect.set(0, 0, decodeFile.getWidth(), decodeFile.getHeight());
                        cdb cdbVar3 = fdbVar3.F;
                        if (cdbVar3 == null) {
                            cdb[] cdbVarArr2 = fdbVar3.I;
                            if (cdbVarArr2.length > 0) {
                                cdbVar3 = cdbVarArr2[0];
                            }
                        }
                        if (cdbVar3 == null) {
                            createBitmap = null;
                            f = 2.0f;
                            b = 2;
                        } else {
                            f = 2.0f;
                            if (cdbVar3.c == 0 || !qu6Var3.u) {
                                bitmap = decodeFile;
                                b = 2;
                                canvas.drawBitmap(cdbVar3.d(), (Rect) null, rect, paint);
                            } else {
                                Matrix matrix = new Matrix();
                                b = 2;
                                bitmap = decodeFile;
                                matrix.postRotate(cdbVar3.c, cdbVar3.d().getWidth() / 2.0f, cdbVar3.d().getHeight() / 2.0f);
                                if ((cdbVar3.c / 90) % 2 != 0) {
                                    float height2 = (cdbVar3.d().getHeight() - cdbVar3.d().getWidth()) / 2.0f;
                                    matrix.postTranslate(height2, -height2);
                                }
                                matrix.postScale(bitmap.getWidth() / cdbVar3.d().getHeight(), bitmap.getHeight() / cdbVar3.d().getWidth());
                                canvas.drawBitmap(cdbVar3.d(), matrix, paint);
                            }
                            if (decodeFile2 != null) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                if (cdbVar3.c == 0 || qu6Var3.u) {
                                    canvas.drawBitmap(decodeFile2, (Rect) null, rect, paint);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(-cdbVar3.c, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                    if ((cdbVar3.c / 90) % 2 != 0) {
                                        float height3 = (decodeFile2.getHeight() - decodeFile2.getWidth()) / 2.0f;
                                        matrix2.postTranslate(height3, -height3);
                                    }
                                    matrix2.postScale(bitmap.getWidth() / decodeFile2.getHeight(), bitmap.getHeight() / decodeFile2.getWidth());
                                    canvas.drawBitmap(decodeFile2, matrix2, paint);
                                }
                            }
                        }
                        if (createBitmap == null) {
                            Utilities.i.b(new yi8(photoViewer, e, (byte) 1));
                            photoViewer.o5.g();
                            photoViewer.f0.invalidate();
                            break;
                        } else {
                            iu6 iu6Var = ju6Var.A;
                            if (iu6Var != null) {
                                ImageReceiver imageReceiver = photoViewer.B4;
                                createBitmap = PhotoViewer.E(createBitmap, iu6Var, new int[]{imageReceiver.V, imageReceiver.W}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.b(new yi8(photoViewer, e, b));
                                photoViewer.o5.g();
                                photoViewer.f0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!qu6Var3.w && (photoViewer.B4.V / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.i0(photoViewer.t4) / f6, photoViewer.g0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.B4.V == 0 || qu6Var3.w) && photoViewer.a6 == 0.0f) {
                                    f2 = 0.0f;
                                    f3 = 0.0f;
                                    f4 = f8;
                                    f5 = f9;
                                } else {
                                    float width3 = createBitmap.getWidth();
                                    float height5 = createBitmap.getHeight();
                                    float f10 = width3 / f;
                                    float f11 = height5 / f;
                                    float sqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                                    float f12 = sqrt * f;
                                    int i8 = (int) f12;
                                    Bitmap createBitmap2 = Bitmap.createBitmap(i8, i8, config);
                                    Canvas canvas2 = new Canvas(createBitmap2);
                                    canvas2.save();
                                    canvas2.rotate((qu6Var3.w ? 0 : photoViewer.B4.V) + photoViewer.a6, sqrt, sqrt);
                                    canvas2.drawBitmap(createBitmap, (f12 - width3) / f, (f12 - height5) / f, (Paint) null);
                                    createBitmap.recycle();
                                    float f13 = f8 / f;
                                    float f14 = f9 / f;
                                    f4 = ((float) Math.sqrt((f14 * f14) + (f13 * f13))) * f;
                                    f2 = (-(f4 - f8)) / f;
                                    f3 = (-(f4 - f9)) / f;
                                    f5 = f4;
                                    createBitmap = createBitmap2;
                                }
                                matrix3.postScale(f4, f5);
                                float f15 = photoViewer.Z5;
                                matrix3.postScale(f15, f15, f4 / f, f5 / f);
                                matrix3.postTranslate(photoViewer.W5 + f2 + Math.max(0, (int) ((photoViewer.i0(photoViewer.t4) - f8) / f)), photoViewer.X5 + f3 + Math.max(0, (int) ((photoViewer.g0() - f9) / f)));
                                photoViewer.o5.W = true;
                                Utilities.i.b(new yi8(photoViewer, e, (byte) 3));
                                li8 li8Var = new li8(photoViewer, (byte) 9);
                                ra8 ra8Var = new ra8(photoViewer, e, li8Var, (byte) 7);
                                in6 in6Var = new in6((byte) 14);
                                cxb cxbVar = thanosEffect.a;
                                if (cxbVar != null) {
                                    cxbVar.c(matrix3, createBitmap, ra8Var, in6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new dxb(matrix3, createBitmap, ra8Var, in6Var));
                                }
                                bm.g3(li8Var, 1200L);
                            }
                        }
                    }
                }
                photoViewer.o5.g();
                photoViewer.f0.invalidate();
                break;
            case 4:
                boolean z5 = this.b;
                String str2 = (String) this.c;
                LinkedHashSet linkedHashSet = (LinkedHashSet) this.d;
                Runnable runnable2 = (Runnable) obj;
                if (!z5) {
                    runnable2.run();
                    break;
                } else {
                    ncb.H3.c(wkc.t0, str2, new s8a(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                de deVar = (de) this.c;
                qmc qmcVar = (qmc) this.d;
                k7d k7dVar = (k7d) obj;
                if (z6) {
                    deVar.b(350L);
                }
                qmcVar.a(k7dVar);
                break;
        }
    }

    public /* synthetic */ u62(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ u62(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
