// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bo extends ep {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bo(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // ep
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                co coVar = (co) obj;
                if (coVar.e != f) {
                    coVar.e = f;
                    coVar.g.invalidate();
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
                ((yi3) obj).setClipProgress(f);
                break;
            case 5:
                ((t31) obj).setInOutOffset(f);
                break;
            case 6:
                yv1.Yd = (int) f;
                break;
            case 7:
                ((pd2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((yb7) obj).d = f;
                break;
            case 9:
                ((o52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((k19) obj).setCrossfadeProgress(f);
                break;
            case 12:
                pb9 pb9Var = (pb9) obj;
                pb9Var.K = f;
                pb9Var.c();
                pb9Var.invalidateSelf();
                break;
            case 13:
                pb9 pb9Var2 = (pb9) obj;
                pb9Var2.L = f;
                pb9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                b8a b8aVar = (b8a) obj;
                if (b8aVar.a != f) {
                    b8aVar.a = f;
                    SecretMediaViewer secretMediaViewer = b8aVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!b8aVar.b) {
                        if (b8aVar.c) {
                            b8aVar.setTranslationY((1.0f - f) * nm.O(24.0f));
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
                        igf igfVar = secretMediaViewer.S;
                        if (igfVar.y != f2) {
                            igfVar.y = f2;
                            igfVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                tie tieVar = (tie) obj;
                tieVar.setAnimationProgress(f);
                tieVar.invalidate();
                break;
            case 18:
                uie uieVar = (uie) obj;
                uieVar.setAnimationProgress(f);
                uieVar.invalidate();
                break;
            case 19:
                sje sjeVar = (sje) obj;
                sjeVar.setAnimationProgress(f);
                sjeVar.invalidate();
                break;
            default:
                ((cbf) obj).D0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((co) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((yi3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((t31) obj).inOutOffset);
            case 6:
                return Float.valueOf(yv1.Yd);
            case 7:
                return Float.valueOf(((pd2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((yb7) obj).d);
            case 9:
                return Float.valueOf(((o52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((k19) obj).W);
            case 12:
                return Float.valueOf(((pb9) obj).K);
            case 13:
                return Float.valueOf(((pb9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((b8a) obj).a);
            case 17:
                return Float.valueOf(((tie) obj).s);
            case 18:
                return Float.valueOf(((uie) obj).h);
            case 19:
                return Float.valueOf(((sje) obj).f);
            default:
                return Float.valueOf(((cbf) obj).x1);
        }
    }
}
