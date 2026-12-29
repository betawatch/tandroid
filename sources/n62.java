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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class n62 implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n62(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048e  */
    @Override // ubf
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
                p62 p62Var = (p62) this.c;
                File file = (File) this.d;
                boolean z = this.b;
                Integer num = (Integer) obj;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = p62Var.e;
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
                            bw6 bw6Var = new bw6(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            bw6Var.L = true;
                            chatAttachAlertPhotoLayout.I0(bw6Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.X1;
                    ChatAttachAlertPhotoLayout.X1 = i42 - 1;
                    bw6 bw6Var2 = new bw6(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    bw6Var2.L = true;
                    chatAttachAlertPhotoLayout.I0(bw6Var2, z, false);
                }
                break;
            case 1:
                o54 o54Var = (o54) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = o54Var.r;
                p54 p54Var = o54Var.x;
                if (p54Var.Q == o54Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        p54Var.H = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        o54Var.w.put(document.id, document);
                    }
                    o54Var.f.put(arrayList2, p54Var.R);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                nbf nbfVar = (nbf) this.d;
                boolean z3 = this.b;
                pa5 pa5Var = (pa5) obj;
                if (pa5Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.o("getSecretPhrase: local phrase unavailable: " + message);
                        nbfVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.V("getSecretPhrase: unlock canceled");
                        if (z3) {
                            nbfVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    nbfVar.a(pa5Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                uv6 uv6Var = (uv6) this.d;
                cdb cdbVar = (cdb) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                fdb fdbVar = photoViewer.r5;
                if (!fdbVar.H || (cdbVarArr = fdbVar.L) == null || cdbVarArr.length <= 0) {
                    photoViewer.v5.setCutOutState(true);
                    photoViewer.h2(false, true);
                } else {
                    hle thanosEffect = photoViewer.r5.getThanosEffect();
                    fdb fdbVar2 = photoViewer.r5;
                    fdbVar2.P = true;
                    fdbVar2.I = cdbVar;
                    Bitmap m = photoViewer.E4.m();
                    int i6 = photoViewer.E4.Y;
                    cdb cdbVar2 = fdbVar2.I;
                    Bitmap e = cdbVar2 == null ? fdbVar2.M : (!z4 || m == null) ? cdbVar2.e() : fdbVar2.f(m);
                    bw6 bw6Var3 = (bw6) photoViewer.j7.get(photoViewer.R4);
                    if (thanosEffect == null) {
                        Utilities.i.b(new kk8(photoViewer, e, b2));
                        photoViewer.r5.g();
                        photoViewer.i0.invalidate();
                        break;
                    } else {
                        fdb fdbVar3 = photoViewer.r5;
                        int i7 = photoViewer.E4.Y;
                        fdbVar3.getClass();
                        String str = bw6Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : fdbVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(bw6Var3.j);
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
                        cdb cdbVar3 = fdbVar3.I;
                        if (cdbVar3 == null) {
                            cdb[] cdbVarArr2 = fdbVar3.L;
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
                            if (cdbVar3.c == 0 || !bw6Var3.u) {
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
                                if (cdbVar3.c == 0 || bw6Var3.u) {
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
                            Utilities.i.b(new kk8(photoViewer, e, (byte) 1));
                            photoViewer.r5.g();
                            photoViewer.i0.invalidate();
                            break;
                        } else {
                            tv6 tv6Var = uv6Var.A;
                            if (tv6Var != null) {
                                ImageReceiver imageReceiver = photoViewer.E4;
                                createBitmap = PhotoViewer.D(createBitmap, tv6Var, new int[]{imageReceiver.Y, imageReceiver.Z}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.b(new kk8(photoViewer, e, b));
                                photoViewer.r5.g();
                                photoViewer.i0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!bw6Var3.w && (photoViewer.E4.Y / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.j0(photoViewer.w4) / f6, photoViewer.h0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.E4.Y == 0 || bw6Var3.w) && photoViewer.d6 == 0.0f) {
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
                                    canvas2.rotate((bw6Var3.w ? 0 : photoViewer.E4.Y) + photoViewer.d6, sqrt, sqrt);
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
                                matrix3.postTranslate(photoViewer.Z5 + f2 + Math.max(0, (int) ((photoViewer.j0(photoViewer.w4) - f8) / f)), photoViewer.a6 + f3 + Math.max(0, (int) ((photoViewer.h0() - f9) / f)));
                                photoViewer.r5.c0 = true;
                                Utilities.i.b(new kk8(photoViewer, e, (byte) 3));
                                zj8 zj8Var = new zj8(photoViewer, (byte) 11);
                                s28 s28Var = new s28((Object) photoViewer, (Object) e, (Object) zj8Var, (byte) 16);
                                ln6 ln6Var = new ln6((byte) 16);
                                fle fleVar = thanosEffect.a;
                                if (fleVar != null) {
                                    fleVar.c(matrix3, createBitmap, s28Var, ln6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new gle(matrix3, createBitmap, s28Var, ln6Var));
                                }
                                nm.i3(zj8Var, 1200L);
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
                    mcb.J3.c(t9f.w0, str2, new aaa(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                ze zeVar = (ze) this.c;
                ubf ubfVar = (ubf) this.d;
                hyf hyfVar = (hyf) obj;
                if (z6) {
                    zeVar.b(350L);
                }
                ubfVar.a(hyfVar);
                break;
        }
    }

    public /* synthetic */ n62(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ n62(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
