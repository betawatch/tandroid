// default package

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ro extends tp {
    public final /* synthetic */ byte b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ro(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override // tp
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                so soVar = (so) obj;
                if (soVar.e != f) {
                    soVar.e = f;
                    soVar.g.invalidate();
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
                ((am3) obj).setClipProgress(f);
                break;
            case 5:
                ((y41) obj).setInOutOffset(f);
                break;
            case 6:
                wx1.Xd = (int) f;
                break;
            case 7:
                ((dg2) obj).setTimeAlpha(f);
                break;
            case 8:
                ((mh7) obj).d = f;
                break;
            case 9:
                ((s72) obj).b(f);
                break;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                break;
            case 11:
                ((r79) obj).setCrossfadeProgress(f);
                break;
            case 12:
                ci9 ci9Var = (ci9) obj;
                ci9Var.K = f;
                ci9Var.c();
                ci9Var.invalidateSelf();
                break;
            case 13:
                ci9 ci9Var2 = (ci9) obj;
                ci9Var2.L = f;
                ci9Var2.invalidateSelf();
                break;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                break;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                break;
            case 16:
                jfa jfaVar = (jfa) obj;
                if (jfaVar.a != f) {
                    jfaVar.a = f;
                    SecretMediaViewer secretMediaViewer = jfaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (!jfaVar.b) {
                        if (jfaVar.c) {
                            jfaVar.setTranslationY((1.0f - f) * cn.O(24.0f));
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
                        i1d i1dVar = secretMediaViewer.S;
                        if (i1dVar.y != f2) {
                            i1dVar.y = f2;
                            i1dVar.v.invalidate();
                            break;
                        }
                    }
                }
                break;
            case 17:
                a4c a4cVar = (a4c) obj;
                a4cVar.setAnimationProgress(f);
                a4cVar.invalidate();
                break;
            case 18:
                b4c b4cVar = (b4c) obj;
                b4cVar.setAnimationProgress(f);
                b4cVar.invalidate();
                break;
            case 19:
                z4c z4cVar = (z4c) obj;
                z4cVar.setAnimationProgress(f);
                z4cVar.invalidate();
                break;
            default:
                ((jwc) obj).D0(f);
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((so) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((am3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((y41) obj).inOutOffset);
            case 6:
                return Float.valueOf(wx1.Xd);
            case 7:
                return Float.valueOf(((dg2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((mh7) obj).d);
            case 9:
                return Float.valueOf(((s72) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((r79) obj).W);
            case 12:
                return Float.valueOf(((ci9) obj).K);
            case 13:
                return Float.valueOf(((ci9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((jfa) obj).a);
            case 17:
                return Float.valueOf(((a4c) obj).s);
            case 18:
                return Float.valueOf(((b4c) obj).h);
            case 19:
                return Float.valueOf(((z4c) obj).f);
            default:
                return Float.valueOf(((jwc) obj).x1);
        }
    }
}
