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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b62 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b62(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048e  */
    @Override // vhc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        j8b[] j8bVarArr;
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
                d62 d62Var = (d62) this.c;
                File file = (File) this.d;
                boolean z = this.b;
                Integer num = (Integer) obj;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = d62Var.e;
                chatAttachAlertPhotoLayout.E0 = false;
                if (file != null && !chatAttachAlertPhotoLayout.d.W0) {
                    ChatAttachAlertPhotoLayout.J1 = false;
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
                            int i4 = ChatAttachAlertPhotoLayout.N1;
                            ChatAttachAlertPhotoLayout.N1 = i4 - 1;
                            rr6 rr6Var = new rr6(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            rr6Var.L = true;
                            chatAttachAlertPhotoLayout.C0(rr6Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.N1;
                    ChatAttachAlertPhotoLayout.N1 = i42 - 1;
                    rr6 rr6Var2 = new rr6(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    rr6Var2.L = true;
                    chatAttachAlertPhotoLayout.C0(rr6Var2, z, false);
                }
                break;
            case 1:
                q34 q34Var = (q34) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = q34Var.r;
                r34 r34Var = q34Var.x;
                if (r34Var.N == q34Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        r34Var.E = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        q34Var.w.put(document.id, document);
                    }
                    q34Var.f.put(arrayList2, r34Var.O);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                ohc ohcVar = (ohc) this.d;
                boolean z3 = this.b;
                r55 r55Var = (r55) obj;
                if (r55Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.m("getSecretPhrase: local phrase unavailable: " + message);
                        ohcVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.S("getSecretPhrase: unlock canceled");
                        if (z3) {
                            ohcVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    ohcVar.a(r55Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                kr6 kr6Var = (kr6) this.d;
                j8b j8bVar = (j8b) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                m8b m8bVar = photoViewer.o5;
                if (!m8bVar.E || (j8bVarArr = m8bVar.I) == null || j8bVarArr.length <= 0) {
                    photoViewer.s5.setCutOutState(true);
                    photoViewer.g2(false, true);
                } else {
                    msb thanosEffect = photoViewer.o5.getThanosEffect();
                    m8b m8bVar2 = photoViewer.o5;
                    m8bVar2.M = true;
                    m8bVar2.F = j8bVar;
                    Bitmap n = photoViewer.B4.n();
                    int i6 = photoViewer.B4.V;
                    j8b j8bVar2 = m8bVar2.F;
                    Bitmap e = j8bVar2 == null ? m8bVar2.J : (!z4 || n == null) ? j8bVar2.e() : m8bVar2.f(n);
                    rr6 rr6Var3 = (rr6) photoViewer.g7.get(photoViewer.O4);
                    if (thanosEffect == null) {
                        Utilities.i.c(new we8(photoViewer, e, b2));
                        photoViewer.o5.g();
                        photoViewer.f0.invalidate();
                        break;
                    } else {
                        m8b m8bVar3 = photoViewer.o5;
                        int i7 = photoViewer.B4.V;
                        m8bVar3.getClass();
                        String str = rr6Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : m8bVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(rr6Var3.j);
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
                        j8b j8bVar3 = m8bVar3.F;
                        if (j8bVar3 == null) {
                            j8b[] j8bVarArr2 = m8bVar3.I;
                            if (j8bVarArr2.length > 0) {
                                j8bVar3 = j8bVarArr2[0];
                            }
                        }
                        if (j8bVar3 == null) {
                            createBitmap = null;
                            f = 2.0f;
                            b = 2;
                        } else {
                            f = 2.0f;
                            if (j8bVar3.c == 0 || !rr6Var3.u) {
                                bitmap = decodeFile;
                                b = 2;
                                canvas.drawBitmap(j8bVar3.d(), (Rect) null, rect, paint);
                            } else {
                                Matrix matrix = new Matrix();
                                b = 2;
                                bitmap = decodeFile;
                                matrix.postRotate(j8bVar3.c, j8bVar3.d().getWidth() / 2.0f, j8bVar3.d().getHeight() / 2.0f);
                                if ((j8bVar3.c / 90) % 2 != 0) {
                                    float height2 = (j8bVar3.d().getHeight() - j8bVar3.d().getWidth()) / 2.0f;
                                    matrix.postTranslate(height2, -height2);
                                }
                                matrix.postScale(bitmap.getWidth() / j8bVar3.d().getHeight(), bitmap.getHeight() / j8bVar3.d().getWidth());
                                canvas.drawBitmap(j8bVar3.d(), matrix, paint);
                            }
                            if (decodeFile2 != null) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                if (j8bVar3.c == 0 || rr6Var3.u) {
                                    canvas.drawBitmap(decodeFile2, (Rect) null, rect, paint);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(-j8bVar3.c, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                    if ((j8bVar3.c / 90) % 2 != 0) {
                                        float height3 = (decodeFile2.getHeight() - decodeFile2.getWidth()) / 2.0f;
                                        matrix2.postTranslate(height3, -height3);
                                    }
                                    matrix2.postScale(bitmap.getWidth() / decodeFile2.getHeight(), bitmap.getHeight() / decodeFile2.getWidth());
                                    canvas.drawBitmap(decodeFile2, matrix2, paint);
                                }
                            }
                        }
                        if (createBitmap == null) {
                            Utilities.i.c(new we8(photoViewer, e, (byte) 1));
                            photoViewer.o5.g();
                            photoViewer.f0.invalidate();
                            break;
                        } else {
                            jr6 jr6Var = kr6Var.A;
                            if (jr6Var != null) {
                                ImageReceiver imageReceiver = photoViewer.B4;
                                createBitmap = PhotoViewer.F(createBitmap, jr6Var, new int[]{imageReceiver.V, imageReceiver.W}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.c(new we8(photoViewer, e, b));
                                photoViewer.o5.g();
                                photoViewer.f0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!rr6Var3.w && (photoViewer.B4.V / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.i0(photoViewer.t4) / f6, photoViewer.g0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.B4.V == 0 || rr6Var3.w) && photoViewer.a6 == 0.0f) {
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
                                    canvas2.rotate((rr6Var3.w ? 0 : photoViewer.B4.V) + photoViewer.a6, sqrt, sqrt);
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
                                Utilities.i.c(new we8(photoViewer, e, (byte) 3));
                                je8 je8Var = new je8(photoViewer, (byte) 9);
                                la8 la8Var = new la8(photoViewer, e, je8Var, (byte) 3);
                                wj6 wj6Var = new wj6((byte) 14);
                                ksb ksbVar = thanosEffect.a;
                                if (ksbVar != null) {
                                    ksbVar.c(matrix3, createBitmap, la8Var, wj6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new lsb(matrix3, createBitmap, la8Var, wj6Var));
                                }
                                gl.e3(je8Var, 1200L);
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
                    u7b.G3.c(dgc.t0, str2, new s4a(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                hd hdVar = (hd) this.c;
                vhc vhcVar = (vhc) this.d;
                k2d k2dVar = (k2d) obj;
                if (z6) {
                    hdVar.b(350L);
                }
                vhcVar.a(k2dVar);
                break;
        }
    }

    public /* synthetic */ b62(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ b62(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
