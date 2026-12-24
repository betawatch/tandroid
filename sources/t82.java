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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t82 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ t82(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0490  */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        ymb[] ymbVarArr;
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
                v82 v82Var = (v82) this.c;
                File file = (File) this.d;
                boolean z = this.b;
                Integer num = (Integer) obj;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v82Var.e;
                chatAttachAlertPhotoLayout.H0 = false;
                if (file != null && !chatAttachAlertPhotoLayout.d.Z0) {
                    ChatAttachAlertPhotoLayout.T1 = false;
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
                            int i4 = ChatAttachAlertPhotoLayout.X1;
                            ChatAttachAlertPhotoLayout.X1 = i4 - 1;
                            a27 a27Var = new a27(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            a27Var.L = true;
                            chatAttachAlertPhotoLayout.I0(a27Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.X1;
                    ChatAttachAlertPhotoLayout.X1 = i42 - 1;
                    a27 a27Var2 = new a27(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    a27Var2.L = true;
                    chatAttachAlertPhotoLayout.I0(a27Var2, z, false);
                }
                break;
            case 1:
                j94 j94Var = (j94) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = j94Var.r;
                k94 k94Var = j94Var.x;
                if (k94Var.Q == j94Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        k94Var.H = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        j94Var.w.put(document.id, document);
                    }
                    j94Var.f.put(arrayList2, k94Var.R);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                dyc dycVar = (dyc) this.d;
                boolean z3 = this.b;
                ye5 ye5Var = (ye5) obj;
                if (ye5Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.o("getSecretPhrase: local phrase unavailable: " + message);
                        dycVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.V("getSecretPhrase: unlock canceled");
                        if (z3) {
                            dycVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    dycVar.a(ye5Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                t17 t17Var = (t17) this.d;
                ymb ymbVar = (ymb) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                bnb bnbVar = photoViewer.r5;
                if (!bnbVar.H || (ymbVarArr = bnbVar.L) == null || ymbVarArr.length <= 0) {
                    photoViewer.v5.setCutOutState(true);
                    photoViewer.h2(false, true);
                } else {
                    t7c thanosEffect = photoViewer.r5.getThanosEffect();
                    bnb bnbVar2 = photoViewer.r5;
                    bnbVar2.P = true;
                    bnbVar2.I = ymbVar;
                    Bitmap m = photoViewer.E4.m();
                    int i6 = photoViewer.E4.Y;
                    ymb ymbVar2 = bnbVar2.I;
                    Bitmap e = ymbVar2 == null ? bnbVar2.M : (!z4 || m == null) ? ymbVar2.e() : bnbVar2.f(m);
                    a27 a27Var3 = (a27) photoViewer.j7.get(photoViewer.R4);
                    if (thanosEffect == null) {
                        Utilities.i.b(new ir8(photoViewer, e, b2));
                        photoViewer.r5.g();
                        photoViewer.i0.invalidate();
                        break;
                    } else {
                        bnb bnbVar3 = photoViewer.r5;
                        int i7 = photoViewer.E4.Y;
                        bnbVar3.getClass();
                        String str = a27Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : bnbVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(a27Var3.j);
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
                        ymb ymbVar3 = bnbVar3.I;
                        if (ymbVar3 == null) {
                            ymb[] ymbVarArr2 = bnbVar3.L;
                            if (ymbVarArr2.length > 0) {
                                ymbVar3 = ymbVarArr2[0];
                            }
                        }
                        if (ymbVar3 == null) {
                            createBitmap = null;
                            f = 2.0f;
                            b = 2;
                        } else {
                            f = 2.0f;
                            if (ymbVar3.c == 0 || !a27Var3.u) {
                                bitmap = decodeFile;
                                b = 2;
                                canvas.drawBitmap(ymbVar3.d(), (Rect) null, rect, paint);
                            } else {
                                Matrix matrix = new Matrix();
                                b = 2;
                                bitmap = decodeFile;
                                matrix.postRotate(ymbVar3.c, ymbVar3.d().getWidth() / 2.0f, ymbVar3.d().getHeight() / 2.0f);
                                if ((ymbVar3.c / 90) % 2 != 0) {
                                    float height2 = (ymbVar3.d().getHeight() - ymbVar3.d().getWidth()) / 2.0f;
                                    matrix.postTranslate(height2, -height2);
                                }
                                matrix.postScale(bitmap.getWidth() / ymbVar3.d().getHeight(), bitmap.getHeight() / ymbVar3.d().getWidth());
                                canvas.drawBitmap(ymbVar3.d(), matrix, paint);
                            }
                            if (decodeFile2 != null) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                if (ymbVar3.c == 0 || a27Var3.u) {
                                    canvas.drawBitmap(decodeFile2, (Rect) null, rect, paint);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(-ymbVar3.c, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                    if ((ymbVar3.c / 90) % 2 != 0) {
                                        float height3 = (decodeFile2.getHeight() - decodeFile2.getWidth()) / 2.0f;
                                        matrix2.postTranslate(height3, -height3);
                                    }
                                    matrix2.postScale(bitmap.getWidth() / decodeFile2.getHeight(), bitmap.getHeight() / decodeFile2.getWidth());
                                    canvas.drawBitmap(decodeFile2, matrix2, paint);
                                }
                            }
                        }
                        if (createBitmap == null) {
                            Utilities.i.b(new ir8(photoViewer, e, (byte) 1));
                            photoViewer.r5.g();
                            photoViewer.i0.invalidate();
                            break;
                        } else {
                            s17 s17Var = t17Var.A;
                            if (s17Var != null) {
                                ImageReceiver imageReceiver = photoViewer.E4;
                                createBitmap = PhotoViewer.F(createBitmap, s17Var, new int[]{imageReceiver.Y, imageReceiver.Z}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.b(new ir8(photoViewer, e, b));
                                photoViewer.r5.g();
                                photoViewer.i0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!a27Var3.w && (photoViewer.E4.Y / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.i0(photoViewer.w4) / f6, photoViewer.g0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.E4.Y == 0 || a27Var3.w) && photoViewer.d6 == 0.0f) {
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
                                    canvas2.rotate((a27Var3.w ? 0 : photoViewer.E4.Y) + photoViewer.d6, sqrt, sqrt);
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
                                float f15 = photoViewer.c6;
                                matrix3.postScale(f15, f15, f4 / f, f5 / f);
                                matrix3.postTranslate(photoViewer.Z5 + f2 + Math.max(0, (int) ((photoViewer.i0(photoViewer.w4) - f8) / f)), photoViewer.a6 + f3 + Math.max(0, (int) ((photoViewer.g0() - f9) / f)));
                                photoViewer.r5.c0 = true;
                                Utilities.i.b(new ir8(photoViewer, e, (byte) 3));
                                vq8 vq8Var = new vq8(photoViewer, (byte) 9);
                                r98 r98Var = new r98((Object) photoViewer, (Object) e, (Object) vq8Var, (byte) 14);
                                hz6 hz6Var = new hz6((byte) 13);
                                r7c r7cVar = thanosEffect.a;
                                if (r7cVar != null) {
                                    r7cVar.c(matrix3, createBitmap, r98Var, hz6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new s7c(matrix3, createBitmap, r98Var, hz6Var));
                                }
                                cn.h3(vq8Var, 1200L);
                            }
                        }
                    }
                }
                photoViewer.r5.g();
                photoViewer.i0.invalidate();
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
                    imb.J3.c(hwc.w0, str2, new hia(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                ef efVar = (ef) this.c;
                kyc kycVar = (kyc) this.d;
                tkd tkdVar = (tkd) obj;
                if (z6) {
                    efVar.b(350L);
                }
                kycVar.a(tkdVar);
                break;
        }
    }

    public /* synthetic */ t82(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ t82(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
