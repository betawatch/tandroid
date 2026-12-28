// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                ((xi3) obj).setClipProgress(f);
                break;
            case 5:
                ((s31) obj).setInOutOffset(f);
                break;
            case 6:
                yv1.Yd = (int) f;
                break;
            case 7:
                ((od2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((sa7) obj).d = f;
                break;
            case 9:
                ((n52) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((tz8) obj).setCrossfadeProgress(f);
                break;
            case 12:
                w99 w99Var = (w99) obj;
                w99Var.K = f;
                w99Var.c();
                w99Var.invalidateSelf();
                break;
            case 13:
                w99 w99Var2 = (w99) obj;
                w99Var2.L = f;
                w99Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                g6a g6aVar = (g6a) obj;
                if (g6aVar.a != f) {
                    g6aVar.a = f;
                    SecretMediaViewer secretMediaViewer = g6aVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!g6aVar.b) {
                        if (g6aVar.c) {
                            g6aVar.setTranslationY((1.0f - f) * nm.O(24.0f));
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
                        lcf lcfVar = secretMediaViewer.S;
                        if (lcfVar.y != f2) {
                            lcfVar.y = f2;
                            lcfVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                xfe xfeVar = (xfe) obj;
                xfeVar.setAnimationProgress(f);
                xfeVar.invalidate();
                break;
            case 18:
                yfe yfeVar = (yfe) obj;
                yfeVar.setAnimationProgress(f);
                yfeVar.invalidate();
                break;
            case 19:
                wge wgeVar = (wge) obj;
                wgeVar.setAnimationProgress(f);
                wgeVar.invalidate();
                break;
            default:
                ((k7f) obj).D0(f);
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
                return Float.valueOf(((xi3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((s31) obj).inOutOffset);
            case 6:
                return Float.valueOf(yv1.Yd);
            case 7:
                return Float.valueOf(((od2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((sa7) obj).d);
            case 9:
                return Float.valueOf(((n52) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((tz8) obj).W);
            case 12:
                return Float.valueOf(((w99) obj).K);
            case 13:
                return Float.valueOf(((w99) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((g6a) obj).a);
            case 17:
                return Float.valueOf(((xfe) obj).s);
            case 18:
                return Float.valueOf(((yfe) obj).h);
            case 19:
                return Float.valueOf(((wge) obj).f);
            default:
                return Float.valueOf(((k7f) obj).x1);
        }
    }
}
