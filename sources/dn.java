// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dn extends fo {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dn(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // fo
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                en enVar = (en) obj;
                if (enVar.e != f) {
                    enVar.e = f;
                    enVar.g.invalidate();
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
                ((mh3) obj).setClipProgress(f);
                break;
            case 5:
                ((y21) obj).setInOutOffset(f);
                break;
            case 6:
                bw1.Md = (int) f;
                break;
            case 7:
                ((ld2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((a97) obj).d = f;
                break;
            case 9:
                ((q52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((xx8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                b89 b89Var = (b89) obj;
                b89Var.H = f;
                b89Var.c();
                b89Var.invalidateSelf();
                break;
            case 13:
                b89 b89Var2 = (b89) obj;
                b89Var2.I = f;
                b89Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                x4a x4aVar = (x4a) obj;
                if (x4aVar.a != f) {
                    x4aVar.a = f;
                    SecretMediaViewer secretMediaViewer = x4aVar.r;
                    secretMediaViewer.R.setAlpha(f);
                    if (!x4aVar.b) {
                        if (x4aVar.c) {
                            x4aVar.setTranslationY((1.0f - f) * pl.O(24.0f));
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
                        jnc jncVar = secretMediaViewer.P;
                        if (jncVar.y != f2) {
                            jncVar.y = f2;
                            jncVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                hsb hsbVar = (hsb) obj;
                hsbVar.setAnimationProgress(f);
                hsbVar.invalidate();
                break;
            case 18:
                isb isbVar = (isb) obj;
                isbVar.setAnimationProgress(f);
                isbVar.invalidate();
                break;
            case 19:
                gtb gtbVar = (gtb) obj;
                gtbVar.setAnimationProgress(f);
                gtbVar.invalidate();
                break;
            default:
                ((njc) obj).C0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((en) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).i1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((mh3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((y21) obj).inOutOffset);
            case 6:
                return Float.valueOf(bw1.Md);
            case 7:
                return Float.valueOf(((ld2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((a97) obj).d);
            case 9:
                return Float.valueOf(((q52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((xx8) obj).T);
            case 12:
                return Float.valueOf(((b89) obj).H);
            case 13:
                return Float.valueOf(((b89) obj).I);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((x4a) obj).a);
            case 17:
                return Float.valueOf(((hsb) obj).s);
            case 18:
                return Float.valueOf(((isb) obj).h);
            case 19:
                return Float.valueOf(((gtb) obj).f);
            default:
                return Float.valueOf(((njc) obj).u1);
        }
    }
}
