// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class qn extends so {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // so
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                rn rnVar = (rn) obj;
                if (rnVar.e != f) {
                    rnVar.e = f;
                    rnVar.g.invalidate();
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
                ((xg3) obj).setClipProgress(f);
                break;
            case 5:
                ((z21) obj).setInOutOffset(f);
                break;
            case 6:
                zv1.Dd = (int) f;
                break;
            case 7:
                ((bd2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((o67) obj).d = f;
                break;
            case 9:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 10:
                ((wt8) obj).setCrossfadeProgress(f);
                break;
            case 11:
                x39 x39Var = (x39) obj;
                x39Var.H = f;
                x39Var.c();
                x39Var.invalidateSelf();
                break;
            case 12:
                x39 x39Var2 = (x39) obj;
                x39Var2.I = f;
                x39Var2.invalidateSelf();
                break;
            case 13:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 14:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 15:
                x0a x0aVar = (x0a) obj;
                if (x0aVar.a != f) {
                    x0aVar.a = f;
                    SecretMediaViewer secretMediaViewer = x0aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!x0aVar.b) {
                        if (x0aVar.c) {
                            x0aVar.setTranslationY((1.0f - f) * hm.N(24.0f));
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
                        uic uicVar = secretMediaViewer.P;
                        if (uicVar.y != f2) {
                            uicVar.y = f2;
                            uicVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 16:
                xnb xnbVar = (xnb) obj;
                xnbVar.setAnimationProgress(f);
                xnbVar.invalidate();
                break;
            case 17:
                ynb ynbVar = (ynb) obj;
                ynbVar.setAnimationProgress(f);
                ynbVar.invalidate();
                break;
            case 18:
                wob wobVar = (wob) obj;
                wobVar.setAnimationProgress(f);
                wobVar.invalidate();
                break;
            default:
                ((zec) obj).I0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((rn) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((xg3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((z21) obj).inOutOffset);
            case 6:
                return Float.valueOf(zv1.Dd);
            case 7:
                return Float.valueOf(((bd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((o67) obj).d);
            case 9:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 10:
                return Float.valueOf(((wt8) obj).T);
            case 11:
                return Float.valueOf(((x39) obj).H);
            case 12:
                return Float.valueOf(((x39) obj).I);
            case 13:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 15:
                return Float.valueOf(((x0a) obj).a);
            case 16:
                return Float.valueOf(((xnb) obj).s);
            case 17:
                return Float.valueOf(((ynb) obj).h);
            case 18:
                return Float.valueOf(((wob) obj).f);
            default:
                return Float.valueOf(((zec) obj).y1);
        }
    }
}
