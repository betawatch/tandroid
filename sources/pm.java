// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pm extends qn {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pm(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // qn
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qm qmVar = (qm) obj;
                if (qmVar.e != f) {
                    qmVar.e = f;
                    qmVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).i1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((tg3) obj).setClipProgress(f);
                break;
            case 5:
                ((l21) obj).setInOutOffset(f);
                break;
            case 6:
                ov1.Ed = (int) f;
                break;
            case 7:
                ((yc2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((w77) obj).d = f;
                break;
            case 9:
                ((d52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((zv8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                y59 y59Var = (y59) obj;
                y59Var.H = f;
                y59Var.c();
                y59Var.invalidateSelf();
                break;
            case 13:
                y59 y59Var2 = (y59) obj;
                y59Var2.I = f;
                y59Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                y2a y2aVar = (y2a) obj;
                if (y2aVar.a != f) {
                    y2aVar.a = f;
                    SecretMediaViewer secretMediaViewer = y2aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!y2aVar.b) {
                        if (y2aVar.c) {
                            y2aVar.setTranslationY((1.0f - f) * gl.O(24.0f));
                        }
                        secretMediaViewer.Q.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.R.setPivotX(r3.getWidth());
                        secretMediaViewer.R.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.R.setScaleX(f3);
                        secretMediaViewer.R.setScaleY(f3);
                        wkc wkcVar = secretMediaViewer.P;
                        if (wkcVar.y != f2) {
                            wkcVar.y = f2;
                            wkcVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                zpb zpbVar = (zpb) obj;
                zpbVar.setAnimationProgress(f);
                zpbVar.invalidate();
                break;
            case 18:
                aqb aqbVar = (aqb) obj;
                aqbVar.setAnimationProgress(f);
                aqbVar.invalidate();
                break;
            case 19:
                yqb yqbVar = (yqb) obj;
                yqbVar.setAnimationProgress(f);
                yqbVar.invalidate();
                break;
            default:
                ((ahc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qm) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((tg3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((l21) obj).inOutOffset);
            case 6:
                return Float.valueOf(ov1.Ed);
            case 7:
                return Float.valueOf(((yc2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((w77) obj).d);
            case 9:
                return Float.valueOf(((d52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((zv8) obj).T);
            case 12:
                return Float.valueOf(((y59) obj).H);
            case 13:
                return Float.valueOf(((y59) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((y2a) obj).a);
            case 17:
                return Float.valueOf(((zpb) obj).s);
            case 18:
                return Float.valueOf(((aqb) obj).h);
            case 19:
                return Float.valueOf(((yqb) obj).f);
            default:
                return Float.valueOf(((ahc) obj).u1);
        }
    }
}
