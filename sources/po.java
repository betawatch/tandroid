// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class po extends rp {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ po(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // rp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                qo qoVar = (qo) obj;
                if (qoVar.e != f) {
                    qoVar.e = f;
                    qoVar.g.invalidate();
                    break;
                }
                break;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                break;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                break;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                break;
            case 4:
                ((ul3) obj).setClipProgress(f);
                break;
            case 5:
                ((t41) obj).setInOutOffset(f);
                break;
            case 6:
                qx1.Yd = (int) f;
                break;
            case 7:
                ((vf2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((dh7) obj).d = f;
                break;
            case 9:
                ((m72) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((n79) obj).setCrossfadeProgress(f);
                break;
            case 12:
                xh9 xh9Var = (xh9) obj;
                xh9Var.K = f;
                xh9Var.c();
                xh9Var.invalidateSelf();
                break;
            case 13:
                xh9 xh9Var2 = (xh9) obj;
                xh9Var2.L = f;
                xh9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                cfa cfaVar = (cfa) obj;
                if (cfaVar.a != f) {
                    cfaVar.a = f;
                    SecretMediaViewer secretMediaViewer = cfaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!cfaVar.b) {
                        if (cfaVar.c) {
                            cfaVar.setTranslationY((1.0f - f) * an.O(24.0f));
                        }
                        secretMediaViewer.T.setAlpha(f);
                        break;
                    } else {
                        secretMediaViewer.U.setPivotX(r3.getWidth());
                        secretMediaViewer.U.setPivotY(r3.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        kke kkeVar = secretMediaViewer.S;
                        if (kkeVar.y != f2) {
                            kkeVar.y = f2;
                            kkeVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                cnd cndVar = (cnd) obj;
                cndVar.setAnimationProgress(f);
                cndVar.invalidate();
                break;
            case 18:
                dnd dndVar = (dnd) obj;
                dndVar.setAnimationProgress(f);
                dndVar.invalidate();
                break;
            case 19:
                bod bodVar = (bod) obj;
                bodVar.setAnimationProgress(f);
                bodVar.invalidate();
                break;
            default:
                ((lfe) obj).D0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((qo) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((ul3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((t41) obj).inOutOffset);
            case 6:
                return Float.valueOf(qx1.Yd);
            case 7:
                return Float.valueOf(((vf2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((dh7) obj).d);
            case 9:
                return Float.valueOf(((m72) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((n79) obj).W);
            case 12:
                return Float.valueOf(((xh9) obj).K);
            case 13:
                return Float.valueOf(((xh9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((cfa) obj).a);
            case 17:
                return Float.valueOf(((cnd) obj).s);
            case 18:
                return Float.valueOf(((dnd) obj).h);
            case 19:
                return Float.valueOf(((bod) obj).f);
            default:
                return Float.valueOf(((lfe) obj).x1);
        }
    }
}
