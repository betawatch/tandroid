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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o62 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ o62(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048f  */
    @Override // fkc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        int i;
        int i2;
        pab[] pabVarArr;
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
                q62 q62Var = (q62) this.c;
                File file = (File) this.d;
                boolean z = this.b;
                Integer num = (Integer) obj;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = q62Var.e;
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
                            ws6 ws6Var = new ws6(i4, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i3, i2);
                            ws6Var.L = true;
                            chatAttachAlertPhotoLayout.C0(ws6Var, z, false);
                            return;
                        }
                    } catch (Exception unused2) {
                        i = 0;
                    }
                    int i32 = i;
                    int i42 = ChatAttachAlertPhotoLayout.N1;
                    ChatAttachAlertPhotoLayout.N1 = i42 - 1;
                    ws6 ws6Var2 = new ws6(i42, file.getAbsolutePath(), num.intValue() != -1 ? 0 : num.intValue(), false, i32, i2);
                    ws6Var2.L = true;
                    chatAttachAlertPhotoLayout.C0(ws6Var2, z, false);
                }
                break;
            case 1:
                m44 m44Var = (m44) this.c;
                boolean z2 = this.b;
                Runnable runnable = (Runnable) this.d;
                ArrayList arrayList = (ArrayList) obj;
                ArrayList arrayList2 = m44Var.r;
                n44 n44Var = m44Var.x;
                if (n44Var.N == m44Var.b) {
                    if (z2) {
                        int size = arrayList2.size();
                        arrayList2.clear();
                        n44Var.E = size == arrayList.size();
                    }
                    arrayList2.addAll(arrayList);
                    int size2 = arrayList.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        Object obj2 = arrayList.get(i5);
                        i5++;
                        TLRPC.Document document = (TLRPC.Document) obj2;
                        m44Var.w.put(document.id, document);
                    }
                    m44Var.f.put(arrayList2, n44Var.O);
                    runnable.run();
                    break;
                }
                break;
            case 2:
                c cVar = (c) this.c;
                yjc yjcVar = (yjc) this.d;
                boolean z3 = this.b;
                v65 v65Var = (v65) obj;
                if (v65Var == null) {
                    Exception exc = cVar.c.f;
                    String message = exc != null ? exc.getMessage() : null;
                    if (!"AUTH_CANCELED".equals(message)) {
                        c.m("getSecretPhrase: local phrase unavailable: " + message);
                        yjcVar.a(null, (message == null || !message.startsWith("AUTH_")) ? "LOCAL_STORAGE_ERROR" : "WALLET_UNLOCK_FAILED");
                        break;
                    } else {
                        c.S("getSecretPhrase: unlock canceled");
                        if (z3) {
                            yjcVar.a(null, "WALLET_SEND_CANCELLED");
                            break;
                        }
                    }
                } else {
                    yjcVar.a(v65Var, null);
                    break;
                }
                break;
            case 3:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                boolean z4 = this.b;
                ps6 ps6Var = (ps6) this.d;
                pab pabVar = (pab) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                sab sabVar = photoViewer.o5;
                if (!sabVar.E || (pabVarArr = sabVar.I) == null || pabVarArr.length <= 0) {
                    photoViewer.s5.setCutOutState(true);
                    photoViewer.g2(false, true);
                } else {
                    tub thanosEffect = photoViewer.o5.getThanosEffect();
                    sab sabVar2 = photoViewer.o5;
                    sabVar2.M = true;
                    sabVar2.F = pabVar;
                    Bitmap n = photoViewer.B4.n();
                    int i6 = photoViewer.B4.V;
                    pab pabVar2 = sabVar2.F;
                    Bitmap e = pabVar2 == null ? sabVar2.J : (!z4 || n == null) ? pabVar2.e() : sabVar2.f(n);
                    ws6 ws6Var3 = (ws6) photoViewer.g7.get(photoViewer.O4);
                    if (thanosEffect == null) {
                        Utilities.i.b(new ug8(photoViewer, e, b2));
                        photoViewer.o5.g();
                        photoViewer.f0.invalidate();
                        break;
                    } else {
                        sab sabVar3 = photoViewer.o5;
                        int i7 = photoViewer.B4.V;
                        sabVar3.getClass();
                        String str = ws6Var3.i;
                        Bitmap decodeFile = str != null ? BitmapFactory.decodeFile(str) : sabVar3.getSourceBitmap();
                        Bitmap decodeFile2 = BitmapFactory.decodeFile(ws6Var3.j);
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
                        pab pabVar3 = sabVar3.F;
                        if (pabVar3 == null) {
                            pab[] pabVarArr2 = sabVar3.I;
                            if (pabVarArr2.length > 0) {
                                pabVar3 = pabVarArr2[0];
                            }
                        }
                        if (pabVar3 == null) {
                            createBitmap = null;
                            f = 2.0f;
                            b = 2;
                        } else {
                            f = 2.0f;
                            if (pabVar3.c == 0 || !ws6Var3.u) {
                                bitmap = decodeFile;
                                b = 2;
                                canvas.drawBitmap(pabVar3.d(), (Rect) null, rect, paint);
                            } else {
                                Matrix matrix = new Matrix();
                                b = 2;
                                bitmap = decodeFile;
                                matrix.postRotate(pabVar3.c, pabVar3.d().getWidth() / 2.0f, pabVar3.d().getHeight() / 2.0f);
                                if ((pabVar3.c / 90) % 2 != 0) {
                                    float height2 = (pabVar3.d().getHeight() - pabVar3.d().getWidth()) / 2.0f;
                                    matrix.postTranslate(height2, -height2);
                                }
                                matrix.postScale(bitmap.getWidth() / pabVar3.d().getHeight(), bitmap.getHeight() / pabVar3.d().getWidth());
                                canvas.drawBitmap(pabVar3.d(), matrix, paint);
                            }
                            if (decodeFile2 != null) {
                                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
                                if (pabVar3.c == 0 || ws6Var3.u) {
                                    canvas.drawBitmap(decodeFile2, (Rect) null, rect, paint);
                                } else {
                                    Matrix matrix2 = new Matrix();
                                    matrix2.postRotate(-pabVar3.c, decodeFile2.getWidth() / 2.0f, decodeFile2.getHeight() / 2.0f);
                                    if ((pabVar3.c / 90) % 2 != 0) {
                                        float height3 = (decodeFile2.getHeight() - decodeFile2.getWidth()) / 2.0f;
                                        matrix2.postTranslate(height3, -height3);
                                    }
                                    matrix2.postScale(bitmap.getWidth() / decodeFile2.getHeight(), bitmap.getHeight() / decodeFile2.getWidth());
                                    canvas.drawBitmap(decodeFile2, matrix2, paint);
                                }
                            }
                        }
                        if (createBitmap == null) {
                            Utilities.i.b(new ug8(photoViewer, e, (byte) 1));
                            photoViewer.o5.g();
                            photoViewer.f0.invalidate();
                            break;
                        } else {
                            os6 os6Var = ps6Var.A;
                            if (os6Var != null) {
                                ImageReceiver imageReceiver = photoViewer.B4;
                                createBitmap = PhotoViewer.E(createBitmap, os6Var, new int[]{imageReceiver.V, imageReceiver.W}, true);
                            }
                            if (createBitmap == null) {
                                Utilities.i.b(new ug8(photoViewer, e, b));
                                photoViewer.o5.g();
                                photoViewer.f0.invalidate();
                                break;
                            } else {
                                Matrix matrix3 = new Matrix();
                                int width2 = createBitmap.getWidth();
                                int height4 = createBitmap.getHeight();
                                if (!ws6Var3.w && (photoViewer.B4.V / 90) % 2 != 0) {
                                    width2 = createBitmap.getHeight();
                                    height4 = createBitmap.getWidth();
                                }
                                float f6 = width2;
                                float f7 = height4;
                                float min = Math.min(photoViewer.i0(photoViewer.t4) / f6, photoViewer.g0() / f7);
                                float f8 = f6 * min;
                                float f9 = f7 * min;
                                if ((photoViewer.B4.V == 0 || ws6Var3.w) && photoViewer.a6 == 0.0f) {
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
                                    canvas2.rotate((ws6Var3.w ? 0 : photoViewer.B4.V) + photoViewer.a6, sqrt, sqrt);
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
                                Utilities.i.b(new ug8(photoViewer, e, (byte) 3));
                                hg8 hg8Var = new hg8(photoViewer, (byte) 9);
                                bc8 bc8Var = new bc8(photoViewer, e, hg8Var, (byte) 4);
                                cl6 cl6Var = new cl6((byte) 14);
                                rub rubVar = thanosEffect.a;
                                if (rubVar != null) {
                                    rubVar.c(matrix3, createBitmap, bc8Var, cl6Var);
                                    Choreographer.getInstance().postFrameCallback(thanosEffect.b);
                                } else {
                                    thanosEffect.c.add(new sub(matrix3, createBitmap, bc8Var, cl6Var));
                                }
                                pl.f3(hg8Var, 1200L);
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
                    aab.G3.c(nic.t0, str2, new q6a(linkedHashSet, runnable2, (byte) 1));
                    break;
                }
            default:
                boolean z6 = this.b;
                qd qdVar = (qd) this.c;
                fkc fkcVar = (fkc) this.d;
                y4d y4dVar = (y4d) obj;
                if (z6) {
                    qdVar.b(350L);
                }
                fkcVar.a(y4dVar);
                break;
        }
    }

    public /* synthetic */ o62(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ o62(boolean z, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = z;
        this.c = obj;
        this.d = obj2;
    }
}
