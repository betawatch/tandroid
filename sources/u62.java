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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u62 implements zmc {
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
    @Override // zmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        gdb[] gdbVarArr;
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
                            uu6 uu6Var = new uu6(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            uu6Var.L = true;
                            chatAttachAlertPhotoLayout.J0(uu6Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.a2;
                    ChatAttachAlertPhotoLayout.a2 = i42 - 1;
                    uu6 uu6Var2 = new uu6(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    uu6Var2.L = true;
                    chatAttachAlertPhotoLayout.J0(uu6Var2, z, false);
                }
                break;
            case 1:
                j54 j54Var = (j54) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = j54Var.r;
                k54 k54Var = j54Var.x;
                if (k54Var.N == j54Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        k54Var.E = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        j54Var.w.put(document.id, document);
                    }
                    j54Var.f.put(arrayList2, k54Var.O);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                smc smcVar = (smc) this.d;
                boolean z3 = this.b;
                z85 z85Var = (z85) obj;
                if (z85Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.m("getSecretPhrase: local phrase unavailable: " + message);
                        smcVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.S("getSecretPhrase: unlock canceled");
                        if (z3) {
                            smcVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    smcVar.a(z85Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                mu6 mu6Var = (mu6) this.d;
                gdb gdbVar = (gdb) obj;
                Drawable[] drawableArr = PhotoViewer.f9;
                jdb jdbVar = photoViewer.o5;
                if (!jdbVar.E || (gdbVarArr = jdbVar.I) == null || gdbVarArr.length <= 0) {
                    photoViewer.s5.setCutOutState(true);
                    photoViewer.g2(false, true);
                } else {
                    nxb thanosEffect = photoViewer.o5.getThanosEffect();
                    jdb jdbVar2 = photoViewer.o5;
                    jdbVar2.M = true;
                    jdbVar2.F = gdbVar;
                    Bitmap n = photoViewer.B4.n();
                    int i6 = photoViewer.B4.V;
                    gdb gdbVar2 = jdbVar2.F;
                    Bitmap e = gdbVar2 == null ? jdbVar2.J : (!z4 || n == null) ? gdbVar2.e() : jdbVar2.f(n);
                    uu6 uu6Var3 = (uu6) photoViewer.g7.get(photoViewer.O4);
                    if (thanosEffect == null) {
                        Utilities.i.b(new cj8(photoViewer, e, b2));
                        photoViewer.o5.g();
                        photoViewer.f0.invalidate();
                        break;
                    } else {
                        jdb jdbVar3 = photoViewer.o5;
                        int i7 = photoViewer.B4.V;
                        jdbVar3.getClass();
                        String str = uu6Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : jdbVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(uu6Var3.j);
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
                        gdb gdbVar3 = jdbVar3.F;
                        if (gdbVar3 == null) {
                            gdb[] gdbVarArr2 = jdbVar3.I;
                            if (gdbVarArr2.length > 0) {
                                gdbVar3 = gdbVarArr2[0];
                            }
                        }
                        if (gdbVar3 == null) {
                            createBitmap = null;
                            f = 2.0f;
                            b = 2;
                        } else {
                            f = 2.0f;
                            if (gdbVar3.c == 0 || !uu6Var3.u) {
                                bitmap = decodeFile;
                                b = 2;
                                canvas.drawBitmap(gdbVar3.d(), (Rect) null, rect, paint);
                            } else {
                                Matrix matrix = new Matrix();
                                b = 2;
                                bitmap = decodeFile;
                                matrix.postRotate(gdbVar3.c, gdbVar3.d().getWidth() / 2.0f, gdbVar3.d().getHeight() / 2.0f);
                                if ((gdbVar3.c / 90) % 2 != 0) {
                                    float height2 = (gdbVar3.d().getHeight() - gdbVar3.d().getWidth()) / 2.0f;
                                    matrix.postTranslate(height2, -height2);
                                }
                                matrix.postScale(bitmap.getWidth() / gdbVar3.d().getHeight(), bitmap.getHeight() / gdbVar3.d().getWidth());
                                canvas.drawBitmap(gdbVar3.d(), matrix, paint);
                            }
                            if (decodeFile2 != null) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                if (gdbVar3.c == 0 || uu6Var3.u) {
                                    canvas.drawBitmap(decodeFile2, (Rect) null, rect, paint);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(-gdbVar3.c, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                    if ((gdbVar3.c / 90) % 2 != 0) {
                                        float height3 = (decodeFile2.getHeight() - decodeFile2.getWidth()) / 2.0f;
                                        matrix2.postTranslate(height3, -height3);
                                    }
                                    matrix2.postScale(bitmap.getWidth() / decodeFile2.getHeight(), bitmap.getHeight() / decodeFile2.getWidth());
                                    canvas.drawBitmap(decodeFile2, matrix2, paint);
                                }
                            }
                        }
                        if (createBitmap == null) {
                            Utilities.i.b(new cj8(photoViewer, e, (byte) 1));
                            photoViewer.o5.g();
                            photoViewer.f0.invalidate();
                            break;
                        } else {
                            lu6 lu6Var = mu6Var.A;
                            if (lu6Var != null) {
                                ImageReceiver imageReceiver = photoViewer.B4;
                                createBitmap = PhotoViewer.F(createBitmap, lu6Var, new int[]{imageReceiver.V, imageReceiver.W}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.b(new cj8(photoViewer, e, b));
                                photoViewer.o5.g();
                                photoViewer.f0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!uu6Var3.w && (photoViewer.B4.V / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.i0(photoViewer.t4) / f6, photoViewer.g0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.B4.V == 0 || uu6Var3.w) && photoViewer.a6 == 0.0f) {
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
                                    canvas2.rotate((uu6Var3.w ? 0 : photoViewer.B4.V) + photoViewer.a6, sqrt, sqrt);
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
                                Utilities.i.b(new cj8(photoViewer, e, (byte) 3));
                                pi8 pi8Var = new pi8(photoViewer, (byte) 9);
                                va8 va8Var = new va8(photoViewer, e, pi8Var, (byte) 7);
                                ln6 ln6Var = new ln6((byte) 14);
                                lxb lxbVar = thanosEffect.a;
                                if (lxbVar != null) {
                                    lxbVar.c(matrix3, createBitmap, va8Var, ln6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new mxb(matrix3, createBitmap, va8Var, ln6Var));
                                }
                                bm.g3(pi8Var, 1200L);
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
                    rcb.H3.c(glc.t0, str2, new w8a(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                de deVar = (de) this.c;
                zmc zmcVar = (zmc) this.d;
                w7d w7dVar = (w7d) obj;
                if (z6) {
                    deVar.b(350L);
                }
                zmcVar.a(w7dVar);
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
